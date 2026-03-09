import axios from 'axios'

const request = axios.create({
  baseURL: 'http://localhost:9090/api',
  timeout: 5000
})

request.interceptors.response.use(
  response => {
    return response.data
  },
  error => {
    console.error('API error:', error)
    return Promise.reject(error)
  }
)

export default request
