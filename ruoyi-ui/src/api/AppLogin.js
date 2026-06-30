import request from '@/utils/request'

// 登录方法
export function login(username, password) {
  const data = {
    username:username,
    password:password,
  }
  return request({
    url: '/system/APPBususer/login',
    headers: {
      isToken: false,
      repeatSubmit: false
    },
    method: 'post',
    data: data
  })
  // // 退出方法
  // export function logout() {
  //   return request({
  //     url: '/logout',
  //     method: 'post'
  //   })
  // }
}
// 获取用户详细信息
export function getInfo() {
  return request({
    url: '/system/APPBususer/appuserinfo',
    method: 'get'
  })
}
