import request from '@/utils/request'

// 查询设备管理列表
export function listBusdev(query) {
  return request({
    url: '/system/busdev/list',
    method: 'get',
    params: query
  })
}

// 查询设备管理详细
export function getBusdev(id) {
  return request({
    url: '/system/busdev/' + id,
    method: 'get'
  })
}

// 新增设备管理
export function addBusdev(data) {
  return request({
    url: '/system/busdev',
    method: 'post',
    data: data
  })
}

// 修改设备管理
export function updateBusdev(data) {
  return request({
    url: '/system/busdev',
    method: 'put',
    data: data
  })
}

// 删除设备管理
export function delBusdev(id) {
  return request({
    url: '/system/busdev/' + id,
    method: 'delete'
  })
}
