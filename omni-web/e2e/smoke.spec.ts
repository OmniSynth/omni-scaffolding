import { expect, test } from '@playwright/test'
import { E2E_PASSWORD, E2E_USER, isBackendUp } from './helpers'

test.describe('管理端冒烟', () => {
  test.beforeEach(async ({ request }, testInfo) => {
    if (!(await isBackendUp(request))) {
      testInfo.skip(true, '后端未启动（需 http://127.0.0.1:8080）')
    }
  })

  test('登录页可打开', async ({ page }) => {
    await page.goto('/login')
    await expect(page.getByRole('heading', { name: 'Omni Admin' })).toBeVisible()
    await expect(page.getByRole('button', { name: '登录' })).toBeVisible()
  })

  test('登录后进入首页并打开岗位管理', async ({ page }) => {
    await page.goto('/login')
    await page.locator('input[autocomplete="username"]').fill(E2E_USER)
    await page.locator('input[autocomplete="current-password"]').fill(E2E_PASSWORD)
    await page.getByRole('button', { name: '登录' }).click()
    await expect(page).toHaveURL(/\/home/, { timeout: 20_000 })
    await expect(page.locator('.el-menu').first()).toBeVisible()

    await page.goto('/system/post')
    await expect(page).toHaveURL(/\/system\/post/)
    await expect(page.getByRole('button', { name: '查询' })).toBeVisible()
    await expect(page.getByRole('button', { name: '新增' })).toBeVisible()
    await expect(page.locator('.el-table')).toBeVisible({ timeout: 15_000 })
  })
})
