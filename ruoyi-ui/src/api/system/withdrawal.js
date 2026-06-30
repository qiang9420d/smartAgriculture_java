import request from '@/utils/request'

// 查询提现申请列表
export function listWithdrawal(query) {
  return request({
    url: '/system/withdrawal/list',
    method: 'get',
    params: query
  })
}

// 查询提现申请详细
export function getWithdrawal(Id) {
  return request({
    url: '/system/withdrawal/' + Id,
    method: 'get'
  })
}

// 新增提现申请
export function addWithdrawal(data) {
  return request({
    url: '/system/withdrawal',
    method: 'post',
    data: data
  })
}

// 修改提现申请
export function updateWithdrawal(data) {
  return request({
    url: '/system/withdrawal',
    method: 'put',
    data: data
  })
}

// 删除提现申请
export function delWithdrawal(Id) {
  return request({
    url: '/system/withdrawal/' + Id,
    method: 'delete'
  })
}
