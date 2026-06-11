/*
 Navicat Premium Dump SQL

 Source Server         : MySQL
 Source Server Type    : MySQL
 Source Server Version : 80043 (8.0.43)
 Source Host           : localhost:3306
 Source Schema         : kg

 Target Server Type    : MySQL
 Target Server Version : 80043 (8.0.43)
 File Encoding         : 65001

 Date: 25/08/2025 13:39:47
*/

SET NAMES utf8mb4;
SET FOREIGN_KEY_CHECKS = 0;

-- ----------------------------
-- Table structure for kg_article
-- ----------------------------
DROP TABLE IF EXISTS `kg_article`;
CREATE TABLE `kg_article`  (
  `id` int NOT NULL AUTO_INCREMENT,
  `title` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL COMMENT '文章标题',
  `content` longtext CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL COMMENT '文章内容',
  `summary` text CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL COMMENT '文章摘要',
  `category_id` int NULL DEFAULT NULL COMMENT '分类ID',
  `author` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '作者',
  `cover_image` varchar(500) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '封面图片',
  `view_count` int NULL DEFAULT 0 COMMENT '浏览次数',
  `status` int NULL DEFAULT 1 COMMENT '状态：0草稿，1发布',
  `publish_time` datetime NULL DEFAULT NULL COMMENT '发布时间',
  `create_time` datetime NULL DEFAULT NULL,
  `update_time` datetime NULL DEFAULT NULL,
  PRIMARY KEY (`id`) USING BTREE,
  INDEX `idx_category`(`category_id` ASC) USING BTREE,
  INDEX `idx_status`(`status` ASC) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 14 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_0900_ai_ci COMMENT = '文章表' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of kg_article
-- ----------------------------
INSERT INTO `kg_article` VALUES (8, '中国共产党百年奋斗的重大成就和历史经验', '<p>中国共产党自1921年成立以来，已经走过了100多年的光辉历程。在这一百多年里，我们党团结带领全国各族人民，完成了新民主主义革命，建立了中华人民共和国，确立了社会主义基本制度，进行了改革开放的伟大革命，开创了中国特色社会主义道路，实现了从站起来、富起来到强起来的历史性飞跃。</p><p>党的百年奋斗重大成就和历史经验，是我们党弥足珍贵的精神财富，是激励全党全国各族人民继续前进的强大精神动力。</p>', '回顾中国共产党百年奋斗历程，总结重大成就和历史经验，为新时代新征程提供宝贵启示。', 1, '党史研究室', '/file/download/f439b1c6d4f14c5eb14de37ce6876459.png', 1258, 1, '2025-08-24 14:45:17', '2025-08-24 14:45:17', '2025-08-24 10:05:49');
INSERT INTO `kg_article` VALUES (9, '习近平新时代中国特色社会主义思想的核心要义', '<p>习近平新时代中国特色社会主义思想是当代中国马克思主义、21世纪马克思主义，是中华文化和中国精神的时代精华，实现了马克思主义中国化时代化新的飞跃。</p><p>这一思想的核心要义包括：坚持和发展中国特色社会主义，总任务是实现社会主义现代化和中华民族伟大复兴；新时代我国社会主要矛盾是人民日益增长的美好生活需要和不平衡不充分的发展之间的矛盾；中国特色社会主义事业总体布局是经济建设、政治建设、文化建设、社会建设、生态文明建设五位一体；战略布局是全面建设社会主义现代化国家、全面深化改革、全面依法治国、全面从严治党四个全面。</p>', '深入解读习近平新时代中国特色社会主义思想的核心要义，帮助党员干部更好地理解和把握这一重要思想的科学内涵。', 2, '理论研究室', '/file/download/94359dd59a7545c594ccbc0c4a1ee510.png', 985, 1, '2025-08-24 14:45:17', '2025-08-24 14:45:17', '2025-08-24 10:05:45');
INSERT INTO `kg_article` VALUES (10, '新时代党的建设总要求解读', '<p>党的十九大报告提出了新时代党的建设总要求，这就是：坚持和加强党的全面领导，坚持党要管党、全面从严治党，以加强党的长期执政能力建设、先进性和纯洁性建设为主线，以党的政治建设为统领，以坚定理想信念宗旨为根基，以调动全党积极性、主动性、创造性为着力点，全面推进党的政治建设、思想建设、组织建设、作风建设、纪律建设，把制度建设贯穿其中，深入推进反腐败斗争，不断提高党的建设质量。</p>', '详细解读新时代党的建设总要求，明确党的建设的目标任务和基本要求。', 3, '党建研究室', '/file/download/5d92a3e72e564762867f0b7187906587.png', 759, 1, '2025-08-24 14:45:17', '2025-08-24 14:45:17', '2025-08-24 10:05:39');
INSERT INTO `kg_article` VALUES (11, '长征精神的历史意义和时代价值', '<p>长征是中国共产党和红军谱写的壮丽史诗，是中华民族伟大复兴历史进程中的巍峨丰碑。长征精神是中国共产党人和红军将士用生命和热血铸就的伟大精神，是中华民族自强不息的民族品格的集中展示，是以爱国主义为核心的民族精神的最高体现。</p><p>长征精神的内涵包括：把全国人民和中华民族的根本利益看得高于一切，坚定革命的理想和信念，坚信正义事业必然胜利的精神；为了救国救民，不怕任何艰难险阻，不惜付出一切牺牲的精神；坚持独立自主、实事求是，一切从实际出发的精神；顾全大局、严守纪律、紧密团结的精神；紧紧依靠人民群众，同人民群众生死相依、患难与共、艰苦奋斗的精神。</p>', '深入探讨长征精神的历史意义和时代价值，激励新时代党员干部传承和弘扬长征精神。', 1, '党史研究室', '/file/download/23a8fbae1ef34a6a86bc079c0d92773a.png', 635, 1, '2025-08-24 14:45:17', '2025-08-24 14:45:17', '2025-08-24 10:05:34');
INSERT INTO `kg_article` VALUES (12, '马克思主义中国化时代化的历史进程', '<p>马克思主义中国化时代化是一个持续的历史进程。中国共产党在领导中国革命、建设、改革的长期实践中，始终坚持把马克思主义基本原理同中国具体实际相结合，不断推进马克思主义中国化时代化，形成了毛泽东思想、邓小平理论、\"三个代表\"重要思想、科学发展观、习近平新时代中国特色社会主义思想等重大理论成果。</p><p>这些理论成果既坚持了马克思主义基本原理，又根据中国具体实际和时代特征进行了创新发展，是马克思主义在中国大地上结出的丰硕成果。</p>', '回顾马克思主义中国化时代化的历史进程，总结宝贵经验，展望未来发展。', 35, '理论研究室', '/file/download/f7e11c1459894af7b6b5d2478ca315c3.png', 893, 1, '2025-08-24 14:45:17', '2025-08-24 14:45:17', '2025-08-24 10:05:29');

-- ----------------------------
-- Table structure for kg_banner
-- ----------------------------
DROP TABLE IF EXISTS `kg_banner`;
CREATE TABLE `kg_banner`  (
  `id` int NOT NULL AUTO_INCREMENT,
  `title` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL COMMENT '轮播图标题',
  `image_url` varchar(500) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL COMMENT '图片链接',
  `link_url` varchar(500) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '跳转链接',
  `sort_order` int NULL DEFAULT 0 COMMENT '排序',
  `status` int NULL DEFAULT 1 COMMENT '状态：0禁用，1启用',
  `create_time` datetime NULL DEFAULT NULL,
  `update_time` datetime NULL DEFAULT NULL,
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 15 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_0900_ai_ci COMMENT = '轮播图表' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of kg_banner
-- ----------------------------
INSERT INTO `kg_banner` VALUES (10, '党史学习平台正式上线', '/file/download/57d46c1ff621408a954cc4cc1e47686b.png', '/article/8', 1, 1, '2025-08-24 14:45:17', '2025-08-24 10:33:29');
INSERT INTO `kg_banner` VALUES (11, '习近平新时代中国特色社会主义思想学习', '/file/download/0c44eddc615f4c0bbd890201a4f6783b.png', '/video/9', 2, 1, '2025-08-24 14:45:17', '2025-08-24 10:33:32');
INSERT INTO `kg_banner` VALUES (12, '新时代党的建设专题', '/file/download/556d2aba68a7494d8f5104cedb39ca84.png', '/article/10', 3, 1, '2025-08-24 14:45:17', '2025-08-24 10:33:38');
INSERT INTO `kg_banner` VALUES (13, '长征精神传承与弘扬', '/file/download/e0781125e1ec44a48d5c9ab202966a7a.png', '/video/11', 4, 1, '2025-08-24 14:45:17', '2025-08-24 10:33:41');
INSERT INTO `kg_banner` VALUES (14, '马克思主义中国化时代化', '/file/download/ebf96301f4e0484fb0b450d7b6bbf754.png', '/article/12', 5, 1, '2025-08-24 14:45:17', '2025-08-24 10:33:45');

-- ----------------------------
-- Table structure for kg_category
-- ----------------------------
DROP TABLE IF EXISTS `kg_category`;
CREATE TABLE `kg_category`  (
  `CategoryNodeId` int NOT NULL AUTO_INCREMENT,
  `CategoryNodeName` varchar(255) CHARACTER SET utf8mb3 COLLATE utf8mb3_general_ci NULL DEFAULT NULL,
  `CategoryNodeCode` varchar(255) CHARACTER SET utf8mb3 COLLATE utf8mb3_general_ci NULL DEFAULT NULL,
  `SystemCode` varchar(255) CHARACTER SET utf8mb3 COLLATE utf8mb3_general_ci NULL DEFAULT NULL,
  `CategoryId` bigint NOT NULL,
  `ParentId` int NULL DEFAULT NULL,
  `ParentCode` varchar(255) CHARACTER SET utf8mb3 COLLATE utf8mb3_general_ci NULL DEFAULT NULL,
  `TreeLevel` int NULL DEFAULT NULL,
  `IsLeaf` int NOT NULL DEFAULT 1,
  `Status` int NULL DEFAULT NULL,
  `FileUuid` varchar(255) CHARACTER SET utf8mb3 COLLATE utf8mb3_general_ci NULL DEFAULT NULL COMMENT '附件uuid',
  `FileName` varchar(255) CHARACTER SET utf8mb3 COLLATE utf8mb3_general_ci NULL DEFAULT NULL COMMENT '节点来源附件',
  `CreateUser` varchar(64) CHARACTER SET utf8mb3 COLLATE utf8mb3_general_ci NULL DEFAULT NULL,
  `CreateTime` datetime NULL DEFAULT NULL,
  `UpdateUser` varchar(64) CHARACTER SET utf8mb3 COLLATE utf8mb3_general_ci NULL DEFAULT NULL,
  `UpdateTime` datetime NULL DEFAULT NULL,
  `Color` varchar(255) CHARACTER SET utf8mb3 COLLATE utf8mb3_general_ci NULL DEFAULT NULL,
  PRIMARY KEY (`CategoryNodeId`) USING BTREE,
  INDEX `categoryId`(`CategoryId` ASC) USING BTREE,
  INDEX `parentId`(`ParentId` ASC) USING BTREE,
  INDEX `parentCode`(`ParentCode` ASC) USING BTREE,
  INDEX `categoryCode`(`CategoryNodeCode` ASC) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 101535 CHARACTER SET = utf8mb3 COLLATE = utf8mb3_general_ci ROW_FORMAT = DYNAMIC;

-- ----------------------------
-- Records of kg_category
-- ----------------------------

-- ----------------------------
-- Table structure for kg_comment
-- ----------------------------
DROP TABLE IF EXISTS `kg_comment`;
CREATE TABLE `kg_comment`  (
  `id` int NOT NULL AUTO_INCREMENT COMMENT '主键ID',
  `content` text CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL COMMENT '评论内容',
  `user_id` int NOT NULL COMMENT '用户ID',
  `user_nickname` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL COMMENT '用户昵称',
  `resource_type` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL COMMENT '资源类型：article, video',
  `resource_id` int NOT NULL COMMENT '资源ID',
  `status` tinyint(1) NOT NULL DEFAULT 1 COMMENT '状态：0禁用，1启用',
  `create_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `update_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  PRIMARY KEY (`id`) USING BTREE,
  INDEX `idx_resource`(`resource_type` ASC, `resource_id` ASC) USING BTREE,
  INDEX `idx_user`(`user_id` ASC) USING BTREE,
  INDEX `idx_status`(`status` ASC) USING BTREE,
  INDEX `idx_create_time`(`create_time` ASC) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 21 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_0900_ai_ci COMMENT = '评论表' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of kg_comment
-- ----------------------------
INSERT INTO `kg_comment` VALUES (14, '这篇文章写得很好，让我对党的历史有了更深刻的理解。', 2, '张三', 'article', 1, 1, '2025-08-24 14:45:17', '2025-08-24 14:45:17');
INSERT INTO `kg_comment` VALUES (15, '视频讲解很详细，对学习习近平新时代中国特色社会主义思想很有帮助。', 3, '李四', 'video', 2, 1, '2025-08-24 14:45:17', '2025-08-24 14:45:17');
INSERT INTO `kg_comment` VALUES (16, '新时代党的建设总要求很全面，为我们指明了方向。', 4, '王五', 'article', 3, 1, '2025-08-24 14:45:17', '2025-08-24 14:45:17');
INSERT INTO `kg_comment` VALUES (17, '长征精神永远值得我们学习和传承。', 2, '张三', 'video', 4, 1, '2025-08-24 14:45:17', '2025-08-24 14:45:17');
INSERT INTO `kg_comment` VALUES (18, '马克思主义中国化时代化是一个持续的历史进程。', 3, '李四', 'article', 5, 1, '2025-08-24 14:45:17', '2025-08-24 14:45:17');
INSERT INTO `kg_comment` VALUES (19, '写的很好', 1, '系统管理员2', 'article', 8, 1, '2025-08-24 10:19:39', '2025-08-24 10:19:39');
INSERT INTO `kg_comment` VALUES (20, 'ok', 1, '系统管理员', 'article', 10, 1, '2025-08-24 10:33:58', '2025-08-24 10:33:58');

-- ----------------------------
-- Table structure for kg_domain
-- ----------------------------
DROP TABLE IF EXISTS `kg_domain`;
CREATE TABLE `kg_domain`  (
  `id` int NOT NULL AUTO_INCREMENT,
  `name` varchar(255) CHARACTER SET utf8mb3 COLLATE utf8mb3_general_ci NOT NULL,
  `description` text CHARACTER SET utf8mb3 COLLATE utf8mb3_general_ci NULL COMMENT '知识图谱描述',
  `nodecount` int NOT NULL DEFAULT 0,
  `shipcount` int NOT NULL,
  `status` int NOT NULL,
  `createuser` varchar(255) CHARACTER SET utf8mb3 COLLATE utf8mb3_general_ci NULL DEFAULT NULL,
  `commend` int NULL DEFAULT 0 COMMENT '推荐',
  `type` int NULL DEFAULT NULL COMMENT '0=手动创建，1=三元组导入，2=excel导入，3=er图构建',
  `createtime` datetime NULL DEFAULT NULL,
  `modifyTime` datetime NULL DEFAULT NULL,
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 1199 CHARACTER SET = utf8mb3 COLLATE = utf8mb3_general_ci ROW_FORMAT = DYNAMIC;

-- ----------------------------
-- Records of kg_domain
-- ----------------------------
INSERT INTO `kg_domain` VALUES (1198, '会议', '', 0, 0, 1, 'admin', 0, NULL, '2025-08-24 18:34:31', '2025-08-24 18:34:47');

-- ----------------------------
-- Table structure for kg_feedback
-- ----------------------------
DROP TABLE IF EXISTS `kg_feedback`;
CREATE TABLE `kg_feedback`  (
  `id` int NOT NULL AUTO_INCREMENT,
  `name` varchar(255) CHARACTER SET utf8mb3 COLLATE utf8mb3_general_ci NULL DEFAULT NULL COMMENT '反馈主题',
  `desc` text CHARACTER SET utf8mb3 COLLATE utf8mb3_general_ci NULL COMMENT '描述',
  `type` int NULL DEFAULT NULL COMMENT '类型',
  `email` varchar(255) CHARACTER SET utf8mb3 COLLATE utf8mb3_general_ci NULL DEFAULT NULL COMMENT '邮箱',
  `createTime` datetime NULL DEFAULT NULL COMMENT '创建时间',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 10 CHARACTER SET = utf8mb3 COLLATE = utf8mb3_general_ci ROW_FORMAT = DYNAMIC;

-- ----------------------------
-- Records of kg_feedback
-- ----------------------------

-- ----------------------------
-- Table structure for kg_graph_link
-- ----------------------------
DROP TABLE IF EXISTS `kg_graph_link`;
CREATE TABLE `kg_graph_link`  (
  `id` bigint NOT NULL AUTO_INCREMENT,
  `from` varchar(100) CHARACTER SET utf8mb3 COLLATE utf8mb3_general_ci NULL DEFAULT NULL,
  `to` varchar(100) CHARACTER SET utf8mb3 COLLATE utf8mb3_general_ci NULL DEFAULT NULL,
  `label` varchar(100) CHARACTER SET utf8mb3 COLLATE utf8mb3_general_ci NULL DEFAULT NULL,
  `domainId` int NULL DEFAULT NULL COMMENT '领域id',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 21 CHARACTER SET = utf8mb3 COLLATE = utf8mb3_general_ci ROW_FORMAT = DYNAMIC;

-- ----------------------------
-- Records of kg_graph_link
-- ----------------------------

-- ----------------------------
-- Table structure for kg_graph_node
-- ----------------------------
DROP TABLE IF EXISTS `kg_graph_node`;
CREATE TABLE `kg_graph_node`  (
  `nodeId` bigint NOT NULL AUTO_INCREMENT COMMENT '主键',
  `nodeKey` varchar(100) CHARACTER SET utf8mb3 COLLATE utf8mb3_general_ci NULL DEFAULT NULL COMMENT '节点唯一标识',
  `tableId` int NULL DEFAULT NULL COMMENT '数据表id',
  `nodeName` varchar(100) CHARACTER SET utf8mb3 COLLATE utf8mb3_general_ci NULL DEFAULT NULL COMMENT '节点名称',
  `type` varchar(100) CHARACTER SET utf8mb3 COLLATE utf8mb3_general_ci NULL DEFAULT NULL COMMENT '节点类型',
  `left` varchar(50) CHARACTER SET utf8mb3 COLLATE utf8mb3_general_ci NULL DEFAULT NULL COMMENT '节点左位置',
  `top` varchar(50) CHARACTER SET utf8mb3 COLLATE utf8mb3_general_ci NULL DEFAULT NULL COMMENT '节点右位置',
  `ico` varchar(100) CHARACTER SET utf8mb3 COLLATE utf8mb3_general_ci NULL DEFAULT NULL COMMENT '节点图标',
  `state` varchar(100) CHARACTER SET utf8mb3 COLLATE utf8mb3_general_ci NULL DEFAULT NULL COMMENT '节点状态',
  `viewOnly` int NULL DEFAULT NULL COMMENT '是否可以拖动，1=是，0=否',
  `sourceId` int NULL DEFAULT NULL COMMENT '数据源id',
  `domainId` int NULL DEFAULT NULL COMMENT '领域id',
  `startNode` int NULL DEFAULT NULL COMMENT '是否是起点',
  PRIMARY KEY (`nodeId`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 37 CHARACTER SET = utf8mb3 COLLATE = utf8mb3_general_ci ROW_FORMAT = DYNAMIC;

-- ----------------------------
-- Records of kg_graph_node
-- ----------------------------

-- ----------------------------
-- Table structure for kg_graph_node_map
-- ----------------------------
DROP TABLE IF EXISTS `kg_graph_node_map`;
CREATE TABLE `kg_graph_node_map`  (
  `id` bigint NOT NULL AUTO_INCREMENT,
  `columnId` int NULL DEFAULT NULL COMMENT '列id',
  `ico` varchar(100) CHARACTER SET utf8mb3 COLLATE utf8mb3_general_ci NULL DEFAULT NULL COMMENT '列图标',
  `isPrimary` int NULL DEFAULT NULL COMMENT '是否主键',
  `itemId` varchar(100) CHARACTER SET utf8mb3 COLLATE utf8mb3_general_ci NULL DEFAULT NULL COMMENT '数据列key',
  `itemCode` varchar(100) CHARACTER SET utf8mb3 COLLATE utf8mb3_general_ci NOT NULL COMMENT '原始数据列字段',
  `isMainEntity` int NOT NULL DEFAULT 0 COMMENT '是否主实体',
  `itemName` varchar(100) CHARACTER SET utf8mb3 COLLATE utf8mb3_general_ci NULL DEFAULT NULL COMMENT '列别名',
  `itemType` varchar(100) CHARACTER SET utf8mb3 COLLATE utf8mb3_general_ci NULL DEFAULT NULL COMMENT '字段类型',
  `nodeId` bigint NULL DEFAULT NULL COMMENT '节点id',
  `domainId` int NULL DEFAULT NULL,
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 321 CHARACTER SET = utf8mb3 COLLATE = utf8mb3_general_ci ROW_FORMAT = DYNAMIC;

-- ----------------------------
-- Records of kg_graph_node_map
-- ----------------------------

-- ----------------------------
-- Table structure for kg_nodedetail
-- ----------------------------
DROP TABLE IF EXISTS `kg_nodedetail`;
CREATE TABLE `kg_nodedetail`  (
  `ID` int NOT NULL AUTO_INCREMENT COMMENT '领域关系主键',
  `DomainId` int NULL DEFAULT NULL COMMENT '知识图谱领域主键',
  `NodeId` int NULL DEFAULT NULL COMMENT '关系定义主键',
  `Status` int NULL DEFAULT 1,
  `Content` longtext CHARACTER SET utf8mb3 COLLATE utf8mb3_general_ci NULL,
  `CreateUser` varchar(255) CHARACTER SET utf8mb3 COLLATE utf8mb3_general_ci NULL DEFAULT NULL,
  `CreateTime` datetime NULL DEFAULT NULL,
  `ModifyUser` varchar(255) CHARACTER SET utf8mb3 COLLATE utf8mb3_general_ci NULL DEFAULT NULL,
  `ModifyTime` datetime NULL DEFAULT NULL,
  PRIMARY KEY (`ID`) USING BTREE,
  INDEX `domainid`(`DomainId` ASC) USING BTREE,
  INDEX `nodeid`(`NodeId` ASC) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 91 CHARACTER SET = utf8mb3 COLLATE = utf8mb3_general_ci ROW_FORMAT = DYNAMIC;

-- ----------------------------
-- Records of kg_nodedetail
-- ----------------------------

-- ----------------------------
-- Table structure for kg_nodedetail_file
-- ----------------------------
DROP TABLE IF EXISTS `kg_nodedetail_file`;
CREATE TABLE `kg_nodedetail_file`  (
  `ID` int NOT NULL AUTO_INCREMENT COMMENT '领域关系主键',
  `DomainId` int NULL DEFAULT NULL COMMENT '知识图谱领域主键',
  `NodeId` int NULL DEFAULT NULL COMMENT '关系定义主键',
  `FileName` varchar(255) CHARACTER SET utf8mb3 COLLATE utf8mb3_general_ci NULL DEFAULT NULL COMMENT '若是本地上传则为文件名称，若是网络链接则保存为链接',
  `ImageType` int NULL DEFAULT 0 COMMENT '0=本地上传,1=网络链接',
  `Status` int NULL DEFAULT 1,
  `CreateUser` varchar(255) CHARACTER SET utf8mb3 COLLATE utf8mb3_general_ci NULL DEFAULT NULL,
  `CreateTime` datetime NULL DEFAULT NULL,
  `ModifyUser` varchar(255) CHARACTER SET utf8mb3 COLLATE utf8mb3_general_ci NULL DEFAULT NULL,
  `ModifyTime` datetime NULL DEFAULT NULL,
  PRIMARY KEY (`ID`) USING BTREE,
  INDEX `domainid`(`DomainId` ASC) USING BTREE,
  INDEX `nodeid`(`NodeId` ASC) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 92 CHARACTER SET = utf8mb3 COLLATE = utf8mb3_general_ci ROW_FORMAT = DYNAMIC;

-- ----------------------------
-- Records of kg_nodedetail_file
-- ----------------------------

-- ----------------------------
-- Table structure for kg_resource_category
-- ----------------------------
DROP TABLE IF EXISTS `kg_resource_category`;
CREATE TABLE `kg_resource_category`  (
  `id` int NOT NULL AUTO_INCREMENT,
  `name` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL COMMENT '分类名称',
  `type` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL COMMENT '分类类型：article/video',
  `sort_order` int NULL DEFAULT 0 COMMENT '排序',
  `status` int NULL DEFAULT 1 COMMENT '状态：0禁用，1启用',
  `create_time` datetime NULL DEFAULT NULL,
  `update_time` datetime NULL DEFAULT NULL,
  `parent_id` int NULL DEFAULT NULL,
  PRIMARY KEY (`id`) USING BTREE,
  INDEX `idx_type`(`type` ASC) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 40 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_0900_ai_ci COMMENT = '资源分类表' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of kg_resource_category
-- ----------------------------
INSERT INTO `kg_resource_category` VALUES (34, '党史学习', 'article', 1, 1, '2025-08-24 14:45:17', '2025-08-24 14:45:17', NULL);
INSERT INTO `kg_resource_category` VALUES (35, '理论学习', 'article', 2, 1, '2025-08-24 14:45:17', '2025-08-24 14:45:17', NULL);
INSERT INTO `kg_resource_category` VALUES (36, '政策解读', 'article', 3, 1, '2025-08-24 14:45:17', '2025-08-24 14:45:17', NULL);
INSERT INTO `kg_resource_category` VALUES (37, '党史视频', 'video', 1, 1, '2025-08-24 14:45:17', '2025-08-24 14:45:17', NULL);
INSERT INTO `kg_resource_category` VALUES (38, '理论讲座', 'video', 2, 1, '2025-08-24 14:45:17', '2025-08-24 14:45:17', NULL);
INSERT INTO `kg_resource_category` VALUES (39, '政策宣讲', 'video', 3, 1, '2025-08-24 14:45:17', '2025-08-24 14:45:17', NULL);

-- ----------------------------
-- Table structure for kg_user
-- ----------------------------
DROP TABLE IF EXISTS `kg_user`;
CREATE TABLE `kg_user`  (
  `id` int NOT NULL AUTO_INCREMENT,
  `username` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL COMMENT '用户名',
  `password` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL COMMENT '密码',
  `email` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '邮箱',
  `phone` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '手机号',
  `nick_name` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '真实姓名',
  `avatar` varchar(500) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '头像',
  `role` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT 'user' COMMENT '角色：admin/user',
  `status` int NULL DEFAULT 1 COMMENT '状态：0禁用，1启用',
  `last_login_time` datetime NULL DEFAULT NULL COMMENT '最后登录时间',
  `create_time` datetime NULL DEFAULT NULL,
  `update_time` datetime NULL DEFAULT NULL,
  PRIMARY KEY (`id`) USING BTREE,
  UNIQUE INDEX `uk_username`(`username` ASC) USING BTREE,
  INDEX `idx_role`(`role` ASC) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 4 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_0900_ai_ci COMMENT = '用户表' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of kg_user
-- ----------------------------
INSERT INTO `kg_user` VALUES (1, 'admin', '123456', '2444444444@qq.com', '', '系统管理员', NULL, 'admin', 1, '2025-08-24 19:19:29', '2025-08-22 01:53:42', '2025-08-24 10:19:51');
INSERT INTO `kg_user` VALUES (2, 'user1', '123456', '2458657561@qq.com', '19999999999', '111', NULL, 'user', 1, '2025-08-24 12:11:52', '2025-08-22 16:49:35', '2025-08-24 04:11:51');
INSERT INTO `kg_user` VALUES (3, '222', '123456', '245865756f1@qq.com', '19999999999', '2222', NULL, 'user', 1, '2025-08-24 18:53:26', '2025-08-24 10:53:22', '2025-08-24 10:53:22');

-- ----------------------------
-- Table structure for kg_video
-- ----------------------------
DROP TABLE IF EXISTS `kg_video`;
CREATE TABLE `kg_video`  (
  `id` int NOT NULL AUTO_INCREMENT,
  `title` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL COMMENT '视频标题',
  `video_url` varchar(500) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL COMMENT '视频链接',
  `cover_image` varchar(500) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '封面图片',
  `duration` int NULL DEFAULT 0 COMMENT '视频时长(秒)',
  `category_id` int NULL DEFAULT NULL COMMENT '分类ID',
  `description` text CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL COMMENT '视频描述',
  `view_count` int NULL DEFAULT 0 COMMENT '播放次数',
  `status` int NULL DEFAULT 1 COMMENT '状态：0禁用，1启用',
  `create_time` datetime NULL DEFAULT NULL,
  `update_time` datetime NULL DEFAULT NULL,
  `author` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL,
  PRIMARY KEY (`id`) USING BTREE,
  INDEX `idx_category`(`category_id` ASC) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 14 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_0900_ai_ci COMMENT = '视频教程表' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of kg_video
-- ----------------------------
INSERT INTO `kg_video` VALUES (9, '党史学习专题讲座：建党百年历程回顾', '/file/download/17afc07c0ae241a7b06c15f67d516311.png', '/file/download/2a6810be5d104d15b95eb76bb30644b5.png', 3600, 4, '本讲座全面回顾了中国共产党从1921年建党到2021年建党百年的光辉历程，深入分析了党在不同历史时期的重要决策和重大成就，帮助党员干部更好地理解党的历史，传承红色基因。', 2160, 1, '2025-08-24 14:45:17', '2025-08-24 10:23:30', '中央党校党史教研部');
INSERT INTO `kg_video` VALUES (10, '习近平新时代中国特色社会主义思想学习辅导', '/file/download/104f6ab62fa34c22a7b71f55d902302f.png', '/file/download/04a1342b1e3e4691ae6600e3c9957acf.png', 2700, 5, '本视频深入解读了习近平新时代中国特色社会主义思想的核心要义、丰富内涵和实践要求，为党员干部学习领会这一重要思想提供了重要辅导。', 1893, 1, '2025-08-24 14:45:17', '2025-08-24 10:29:47', '中央党校理论教研部');
INSERT INTO `kg_video` VALUES (11, '新时代党的建设理论与实践', '/file/download/7bb29ab86b1341e1b03c6a70044c7d0d.png', '/file/download/0348d611cc084cd1a06fcba26c756de7.png', 3300, 5, '本讲座系统阐述了新时代党的建设总要求，深入分析了党的政治建设、思想建设、组织建设、作风建设、纪律建设等方面的重要理论和实践问题。', 1564, 1, '2025-08-24 14:45:17', '2025-08-24 10:18:49', '中央党校党建教研部');
INSERT INTO `kg_video` VALUES (12, '长征精神与新时代使命担当', '/file/download/640c56f0a8c245bea4e61b25899c182d.png', '/file/download/821c35320e354497a266ac0acf70f8cb.png', 2400, 4, '本视频通过讲述长征故事，深入阐释长征精神的丰富内涵，激励新时代党员干部传承和弘扬长征精神，在新时代新征程中担当作为。', 1233, 1, '2025-08-24 14:45:17', '2025-08-24 10:18:57', '中央党史和文献研究院');
INSERT INTO `kg_video` VALUES (13, '马克思主义基本原理与当代中国', '/file/download/98117e4f0c5345839b880b298034b731.png', '/file/download/a69f624f00754ab78e9eb76dc62fdbe1.png', 3000, 5, '本讲座深入阐述了马克思主义基本原理，分析了马克思主义与中国具体实际相结合的历史进程，探讨了马克思主义在当代中国的创新发展。', 1782, 1, '2025-08-24 14:45:17', '2025-08-24 10:19:07', '中央党校马克思主义学院');

-- ----------------------------
-- Table structure for meta_data_column
-- ----------------------------
DROP TABLE IF EXISTS `meta_data_column`;
CREATE TABLE `meta_data_column`  (
  `DataColumnId` int NOT NULL AUTO_INCREMENT COMMENT '数据列id',
  `DataTableId` int NULL DEFAULT NULL COMMENT '数据表id',
  `DataColumnCode` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '数据列名称',
  `DataColumnName` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '数据列别名',
  `DataColumnComment` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '数据列描述',
  `DataColumnType` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '数据类型',
  `IsPrimary` int NULL DEFAULT NULL COMMENT '是否主键',
  `Status` int NULL DEFAULT 1 COMMENT '状态:0停用1启用',
  `CreateUser` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '创建人',
  `CreateTime` datetime NULL DEFAULT NULL COMMENT '创建时间',
  `UpdateUser` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '修改人',
  `UpdateTime` datetime NULL DEFAULT NULL COMMENT '修改时间',
  PRIMARY KEY (`DataColumnId`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 232 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_0900_ai_ci ROW_FORMAT = DYNAMIC;

-- ----------------------------
-- Records of meta_data_column
-- ----------------------------

-- ----------------------------
-- Table structure for meta_data_source
-- ----------------------------
DROP TABLE IF EXISTS `meta_data_source`;
CREATE TABLE `meta_data_source`  (
  `DataSourceId` int NOT NULL AUTO_INCREMENT COMMENT '数据源主键',
  `DbType` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '数据源类型',
  `DriverName` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL,
  `IPAndPort` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT 'IP及端口号',
  `ConnectUrl` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT 'url',
  `DbName` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '数据库别名',
  `DbCode` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '数据库名称',
  `DbUserName` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '用户名',
  `DbPassWord` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '密码',
  `MaxPoolSize` int NULL DEFAULT NULL COMMENT '最大连接数',
  `Status` int NULL DEFAULT 1 COMMENT '状态 0禁用 1启用(默认)',
  `DatabaseCoding` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '数据库编码',
  `Transcoding` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '转换编码',
  `CreateUser` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL,
  `CreateTime` datetime NULL DEFAULT NULL,
  `UpdateUser` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL,
  `UpdateTime` datetime NULL DEFAULT NULL,
  PRIMARY KEY (`DataSourceId`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 7 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_0900_ai_ci COMMENT = '数据源' ROW_FORMAT = DYNAMIC;

-- ----------------------------
-- Records of meta_data_source
-- ----------------------------

-- ----------------------------
-- Table structure for meta_data_table
-- ----------------------------
DROP TABLE IF EXISTS `meta_data_table`;
CREATE TABLE `meta_data_table`  (
  `DataTableId` int NOT NULL AUTO_INCREMENT COMMENT '数据表主键',
  `DatasourceId` int NULL DEFAULT NULL COMMENT '数据源id',
  `DataTableCode` varchar(128) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '表名',
  `DataTableName` varchar(128) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '表别名',
  `Status` int NULL DEFAULT 1 COMMENT '记录状态',
  `CreateUser` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '创建用户',
  `CreateTime` timestamp NULL DEFAULT NULL COMMENT '创建时间',
  `UpdateUser` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '修改用户',
  `UpdateTime` timestamp NULL DEFAULT NULL COMMENT '修改时间',
  PRIMARY KEY (`DataTableId`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 21 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_0900_ai_ci ROW_FORMAT = DYNAMIC;

-- ----------------------------
-- Records of meta_data_table
-- ----------------------------

SET FOREIGN_KEY_CHECKS = 1;
