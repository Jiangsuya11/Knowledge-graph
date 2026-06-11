package com.warmer.web.controller;

import com.warmer.base.util.*;
import com.warmer.web.config.WebAppConfig;
import com.warmer.web.result.CommonResult;
import org.apache.commons.fileupload.FileUploadException;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.multipart.MultipartHttpServletRequest;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.*;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;


@Controller
@RequestMapping("/file")
public class FileController extends BaseController {
	@Autowired
	private WebAppConfig appConfig;
	@Autowired
	private QiniuUploadService qiniuUploadService;

	@PostMapping("/upload")
	@ResponseBody
	public CommonResult<List<FileResult>> upload(HttpServletRequest req) {
		List<FileResult> fre = new ArrayList<FileResult>();
		List<MultipartFile> files = ((MultipartHttpServletRequest) req).getFiles("file");
		String filePath = appConfig.getImageLocation();
		try {
			for (MultipartFile file : files) {
				FileResult fileResult = new FileResult();
				//String contentType = file.getContentType();
				String rootFileName = file.getOriginalFilename();
				String fileName = ImageUtil.saveImg(file, filePath);
				if (StringUtils.isNotBlank(fileName)) {
					String success = "上传成功";
					log.info(success);
					fileResult.setMessage(success);
					fileResult.setName(rootFileName);
					fileResult.setStatus(0);
					String src="/file/download/";
					fileResult.setUrl(src + fileName);
					fre.add(fileResult);
				}
			}
			return CommonResult.success(fre);
		} catch (IOException e) {
			log.error(e.getMessage());
			return CommonResult.failed("文件上传失败：" + e.getMessage());
		}
	}
	
	//文件下载相关代码
	@GetMapping(value = "/download/{fileName}")
	public void downloadFile(@PathVariable("fileName")String fileName, HttpServletResponse response) {
		// 根据文件类型选择不同的路径
		String filePath;
		String[] arr = fileName.split("\\.");
		String suffix = arr.length > 1 ? arr[1].toLowerCase() : "";
		
		// CSV文件使用通用路径，其他文件使用图片路径
		if ("csv".equalsIgnoreCase(suffix)) {
			filePath = appConfig.getLocation();
		} else {
			filePath = appConfig.getImageLocation();
		}
		
		String fileUrl = filePath + File.separator + fileName;
		File file = new File(fileUrl);

		if (file.exists()) {
			try {
				// 根据文件类型设置不同的处理方式
				if ("csv".equalsIgnoreCase(suffix)) {
					// CSV文件：强制下载，添加UTF-8 BOM避免乱码
					response.setContentType("text/csv;charset=UTF-8");
					response.addHeader("Content-Disposition", "attachment;fileName=" + fileName);
					
					byte[] buffer = new byte[1024];
					FileInputStream fis = null;
					BufferedInputStream bis = null;
					try {
						fis = new FileInputStream(file);
						bis = new BufferedInputStream(fis);
						OutputStream os = response.getOutputStream();
						
						// 添加UTF-8 BOM标识，避免CSV文件在Excel中打开乱码
						os.write(new byte[]{(byte) 0xEF, (byte) 0xBB, (byte) 0xBF});
						
						int i = bis.read(buffer);
						while (i != -1) {
							try {
								os.write(buffer, 0, i);
								i = bis.read(buffer);
							} catch (IOException e) {
								// 如果写入失败，可能是连接断开
								if (e.getMessage() != null && e.getMessage().contains("Connection reset by peer")) {
									log.info("客户端连接中断，停止文件传输: " + fileName);
									break;
								}
								throw e;
							}
						}
						os.flush();
					} finally {
						if (bis != null) {
							try {
								bis.close();
							} catch (IOException e) {
								log.error("关闭BufferedInputStream失败", e);
							}
						}
						if (fis != null) {
							try {
								fis.close();
							} catch (IOException e) {
								log.error("关闭FileInputStream失败", e);
							}
						}
					}
				} else if ("jpg".equals(suffix) || "jpeg".equals(suffix) || 
						   "png".equals(suffix) || "gif".equals(suffix) || 
						   "webp".equals(suffix)) {
					// 图片文件：直接显示，设置缓存
					if ("jpg".equals(suffix) || "jpeg".equals(suffix)) {
						response.setContentType("image/jpeg");
					} else if ("png".equals(suffix)) {
						response.setContentType("image/png");
					} else if ("gif".equals(suffix)) {
						response.setContentType("image/gif");
					} else if ("webp".equals(suffix)) {
						response.setContentType("image/webp");
					}
					
					// 设置缓存头，避免重复请求
					response.setHeader("Cache-Control", "max-age=31536000");
					response.setHeader("Expires", "31536000");
					
					// 读取并输出文件
					byte[] buffer = new byte[1024];
					FileInputStream fis = null;
					BufferedInputStream bis = null;
					try {
						fis = new FileInputStream(file);
						bis = new BufferedInputStream(fis);
						OutputStream os = response.getOutputStream();
						
						int i = bis.read(buffer);
						while (i != -1) {
							try {
								os.write(buffer, 0, i);
								i = bis.read(buffer);
							} catch (IOException e) {
								// 如果写入失败，可能是连接断开
								if (e.getMessage() != null && e.getMessage().contains("Connection reset by peer")) {
									log.info("客户端连接中断，停止文件传输: " + fileName);
									break;
								}
								throw e;
							}
						}
						os.flush();
					} finally {
						if (bis != null) {
							try {
								bis.close();
							} catch (IOException e) {
								log.error("关闭BufferedInputStream失败", e);
							}
						}
						if (fis != null) {
							try {
								fis.close();
							} catch (IOException e) {
								log.error("关闭FileInputStream失败", e);
							}
						}
					}
				} else {
					// 其他文件：强制下载
					response.setContentType("application/octet-stream");
					response.addHeader("Content-Disposition", "attachment;fileName=" + fileName);
					
					byte[] buffer = new byte[1024];
					FileInputStream fis = null;
					BufferedInputStream bis = null;
					try {
						fis = new FileInputStream(file);
						bis = new BufferedInputStream(fis);
						OutputStream os = response.getOutputStream();
						
						int i = bis.read(buffer);
						while (i != -1) {
							try {
								os.write(buffer, 0, i);
								i = bis.read(buffer);
							} catch (IOException e) {
								// 如果写入失败，可能是连接断开
								if (e.getMessage() != null && e.getMessage().contains("Connection reset by peer")) {
									log.info("客户端连接中断，停止文件传输: " + fileName);
									break;
								}
								throw e;
							}
						}
						os.flush();
					} finally {
						if (bis != null) {
							try {
								bis.close();
							} catch (IOException e) {
								log.error("关闭BufferedInputStream失败", e);
							}
						}
						if (fis != null) {
							try {
								fis.close();
							} catch (IOException e) {
								log.error("关闭FileInputStream失败", e);
							}
						}
					}
				}
			} catch (org.apache.catalina.connector.ClientAbortException e) {
				// 客户端中断连接，这是正常情况，不需要记录错误日志
				log.info("客户端中断文件下载: " + fileName + " - " + e.getMessage());
			} catch (IOException e) {
				// 检查是否是连接中断
				if (e.getMessage() != null && e.getMessage().contains("Connection reset by peer")) {
					log.info("客户端连接中断: " + fileName + " - " + e.getMessage());
				} else {
					log.error("文件读取IO异常: " + fileName, e);
					response.setStatus(HttpServletResponse.SC_INTERNAL_SERVER_ERROR);
				}
			} catch (Exception e) {
				log.error("读取文件失败: " + fileName, e);
				response.setStatus(HttpServletResponse.SC_INTERNAL_SERVER_ERROR);
			}
		} else {
			log.error("文件不存在: " + fileUrl);
			response.setStatus(HttpServletResponse.SC_NOT_FOUND);
		}
	}

	@PostMapping("/qiniuUpload")
	@ResponseBody
	public CommonResult<List<FileResult>> qiniuUpload(HttpServletRequest req,HttpServletResponse response){
		List<FileResult> fre = new ArrayList<FileResult>();
		List<MultipartFile> files = ((MultipartHttpServletRequest) req).getFiles("file");
		try {
			for (MultipartFile file : files) {
				String fileName = file.getOriginalFilename();
				String url="http://"+qiniuUploadService.uploadImage(file,fileName);
				FileResult fileResult = new FileResult();
				if (StringUtils.isNotBlank(url)) {
					String success = "上传成功";
					fileResult.setMessage(success);
					fileResult.setMessage(success);
					fileResult.setName(fileName);
					fileResult.setStatus(0);
					fileResult.setUrl(url);
					fre.add(fileResult);
				}
			}
			return CommonResult.success(fre);
		} catch (Exception e) {
			log.error(e.getMessage());
			return CommonResult.failed("文件上传失败：" + e.getMessage());
		}
	}
}