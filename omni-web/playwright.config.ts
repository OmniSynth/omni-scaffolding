import { defineConfig, devices } from '@playwright/test'

/**
 * 管理端 E2E。默认起独立 Vite（5174）并注入与后端一致的加签密钥。
 * 需本机后端 http://127.0.0.1:8080 已启动；否则相关用例 skip。
 */
const signSecret =
  process.env.VITE_OMNI_SIGN_SECRET ||
  process.env.OMNI_SIGN_SECRET ||
  'aS0mF6xP5mX3zS9hX0kN8gR2nC6iI8rC'

export default defineConfig({
  testDir: './e2e',
  fullyParallel: false,
  forbidOnly: !!process.env.CI,
  retries: 0,
  workers: 1,
  timeout: 60_000,
  reporter: [['list'], ['html', { open: 'never', outputFolder: 'playwright-report' }]],
  use: {
    baseURL: 'http://127.0.0.1:5174',
    trace: 'on-first-retry',
    screenshot: 'only-on-failure',
  },
  projects: [{ name: 'chromium', use: { ...devices['Desktop Chrome'] } }],
  webServer: {
    command: 'npm run dev -- --host 127.0.0.1 --port 5174',
    url: 'http://127.0.0.1:5174',
    reuseExistingServer: false,
    timeout: 120_000,
    env: {
      ...process.env,
      VITE_OMNI_SIGN_SECRET: signSecret,
    },
  },
})
