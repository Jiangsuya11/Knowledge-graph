export const isLoggedIn = state => !!state.token

export const currentUser = state => state.userInfo

export const isAdmin = state => state.isAdmin

export const token = state => state.token
