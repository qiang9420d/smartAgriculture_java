import Cookies from 'js-cookie'

const TokenKey = 'Admin-Token'
const TokenKey_2 = 'APP_Token'

export function getToken() {
  return Cookies.get(TokenKey)
}

export function setToken(token) {
  return Cookies.set(TokenKey, token)
}

export function removeToken() {
  return Cookies.remove(TokenKey)
}

export function setToken_2(token) {
  return Cookies.set(TokenKey_2, token)
}
export function getToken_2() {
  return Cookies.get(TokenKey_2)
}
export function removeToken_2() {
  return Cookies.remove(TokenKey_2)
}
