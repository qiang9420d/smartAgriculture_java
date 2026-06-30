import request from '@/utils/request'

//查询首页信息
 export function Get_home_info(query) {
  return request({
    url: '/system/mqtt/getHomeInfo',
    method: 'post',
    params: query
  })
}
//APP查询首页信息
export function app_get_home_info(query) {
  return request({
    url: '/system/APPMqtt/getHomeInfo',
    method: 'post',
    params: query
  })
}
//APP查询设备列表
export function app_get_devlist(query) {
  return request({
    url: '/system/APPBususer/getDevList',
    method: 'get',
  })
}
