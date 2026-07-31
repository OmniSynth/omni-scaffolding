import type { APIRequestContext } from '@playwright/test'

const API = process.env.OMNI_E2E_API || 'http://127.0.0.1:8080'

export const E2E_USER = process.env.OMNI_E2E_USER || 'admin'
export const E2E_PASSWORD = process.env.OMNI_E2E_PASSWORD || 'admin123'

export async function isBackendUp(request: APIRequestContext): Promise<boolean> {
  try {
    const res = await request.get(`${API}/actuator/health`, { timeout: 3_000 })
    return res.ok()
  } catch {
    return false
  }
}
