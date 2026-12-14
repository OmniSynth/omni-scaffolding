import { LoginSignHeaders } from '@/utils/signHeaders'
import type { LoginTicketView } from '@/types/api'
import { getData } from '@/utils/request'

/**
 * 拉取服务端一次性登录 ticket，并组装 `X-Omni-Login-Ticket` 请求头。
 * 后端关闭 ticket（enabled=false）或不返回 ticket 时返回空对象，登录可不带该头。
 * 密钥只在服务端，前端禁止配置任何签名 secret。
 */
export async function buildLoginSignHeaders(): Promise<Record<string, string>> {
  const ticketView = await getData<LoginTicketView>('/auth/login-ticket')
  if (!ticketView?.enabled || !ticketView.ticket) {
    return {}
  }
  return {
    [LoginSignHeaders.TICKET]: ticketView.ticket,
  }
}
