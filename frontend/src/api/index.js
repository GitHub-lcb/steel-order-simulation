import request from './request'

export function getSteelCategories() {
  return request.get('/steel-categories')
}

export function saveSteelCategory(data) {
  return request.post('/steel-categories', data)
}

export function updateSteelCategory(id, data) {
  return request.put(`/steel-categories/${id}`, data)
}

export function deleteSteelCategory(id) {
  return request.delete(`/steel-categories/${id}`)
}

export function getRegions() {
  return request.get('/regions')
}

export function saveRegion(data) {
  return request.post('/regions', data)
}

export function updateRegion(id, data) {
  return request.put(`/regions/${id}`, data)
}

export function deleteRegion(id) {
  return request.delete(`/regions/${id}`)
}

export function getTransportMethods() {
  return request.get('/transport-methods')
}

export function saveTransportMethod(data) {
  return request.post('/transport-methods', data)
}

export function updateTransportMethod(id, data) {
  return request.put(`/transport-methods/${id}`, data)
}

export function deleteTransportMethod(id) {
  return request.delete(`/transport-methods/${id}`)
}

export function getQuantityRules() {
  return request.get('/quantity-rules')
}

export function saveQuantityRule(data) {
  return request.post('/quantity-rules', data)
}

export function updateQuantityRule(id, data) {
  return request.put(`/quantity-rules/${id}`, data)
}

export function deleteQuantityRule(id) {
  return request.delete(`/quantity-rules/${id}`)
}

export function simulateOrder(data) {
  return request.post('/order/simulate', data)
}
