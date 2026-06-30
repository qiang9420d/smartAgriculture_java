import request from '@/utils/request'

// 查询第三方用户体系列表
export function listBususer(query) {
  return request({
    url: '/system/bususer/list',
    method: 'get',
    params: query
  })
}

// 查询第三方用户体系详细
export function getBususer(id) {
  return request({
    url: '/system/bususer/' + id,
    method: 'get'
  })
}

// 新增第三方用户体系
export function addBususer(data) {
  return request({
    url: '/system/bususer',
    method: 'post',
    data: data
  })
}

// 修改第三方用户体系
export function updateBususer(data) {
  return request({
    url: '/system/bususer',
    method: 'put',
    data: data
  })
}

// 删除第三方用户体系
export function delBususer(id) {
  return request({
    url: '/system/bususer/' + id,
    method: 'delete'
  })
}
