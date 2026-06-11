import Vue from 'vue'
import Vuex from 'vuex'
import createPersistedState from 'vuex-persistedstate'
import { getToken, setToken, removeToken } from '@/utils/auth'

Vue.use(Vuex)

export default new Vuex.Store({
  state: {
    token: getToken(),
    userInfo: null,
    isAdmin: false
  },
  plugins: [
    createPersistedState({
      paths: ['token', 'userInfo', 'isAdmin'],
      storage: window.localStorage,
      key: 'party-building-kg-store'
    })
  ],
  mutations: {
    SET_TOKEN: (state, token) => {
      state.token = token
    },
    SET_USER_INFO: (state, userInfo) => {
      state.userInfo = userInfo
      state.isAdmin = userInfo && userInfo.role === 'admin'
    },
    CLEAR_USER_INFO: (state) => {
      state.token = null
      state.userInfo = null
      state.isAdmin = false
    }
  },
  actions: {
    login({ commit }, userInfo) {
      return new Promise((resolve, reject) => {
        try {
          const userData = {
            id: userInfo.id,
            username: userInfo.username,
            nickname: userInfo.nickName || userInfo.nickname || userInfo.username,
            role: userInfo.role || 'user',
            email: userInfo.email,
            phone: userInfo.phone
          }
          
          const token = 'token-' + userInfo.id + '-' + Date.now()
          
          commit('SET_TOKEN', token)
          commit('SET_USER_INFO', userData)
          setToken(token)
          resolve(userData)
        } catch (error) {
          reject(error)
        }
      })
    },
    logout({ commit }) {
      commit('CLEAR_USER_INFO')
      removeToken()
    },
    
    initUserState({ commit, state }) {
      if (state.token && !state.userInfo) {
        console.log('从持久化数据恢复用户状态')
      }
    }
  },
  getters: {
    isLoggedIn: state => !!state.token,
    currentUser: state => state.userInfo,
    isAdmin: state => state.isAdmin
  }
})
