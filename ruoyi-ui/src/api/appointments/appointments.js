import request from '@/utils/request'

// 查询预约信息列表
export function listAppointments(query) {
  return request({
    url: '/appointments/appointments/list',
    method: 'get',
    params: query
  })
}

// 查询预约信息详细
export function getAppointments(appointmentId) {
  return request({
    url: '/appointments/appointments/' + appointmentId,
    method: 'get'
  })
}

// 新增预约信息
export function addAppointments(data) {
  return request({
    url: '/appointments/appointments',
    method: 'post',
    data: data
  })
}

// 修改预约信息
export function updateAppointments(data) {
  return request({
    url: '/appointments/appointments',
    method: 'put',
    data: data
  })
}

// 删除预约信息
export function delAppointments(appointmentId) {
  return request({
    url: '/appointments/appointments/' + appointmentId,
    method: 'delete'
  })
}
