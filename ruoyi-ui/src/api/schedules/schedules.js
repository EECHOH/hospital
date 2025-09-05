import request from '@/utils/request'

// 查询医生排班列表
export function listSchedules(query) {
  return request({
    url: '/schedules/schedules/list',
    method: 'get',
    params: query
  })
}

// 查询医生排班详细
export function getSchedules(scheduleId) {
  return request({
    url: '/schedules/schedules/' + scheduleId,
    method: 'get'
  })
}

// 新增医生排班
export function addSchedules(data) {
  return request({
    url: '/schedules/schedules',
    method: 'post',
    data: data
  })
}

// 修改医生排班
export function updateSchedules(data) {
  return request({
    url: '/schedules/schedules',
    method: 'put',
    data: data
  })
}

// 删除医生排班
export function delSchedules(scheduleId) {
  return request({
    url: '/schedules/schedules/' + scheduleId,
    method: 'delete'
  })
}
