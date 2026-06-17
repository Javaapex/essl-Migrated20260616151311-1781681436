import { test, expect } from '@playwright/test';

const baseUrl = process.env.BASE_URL || 'http://localhost:64592';

test('Verify / renders with title 'Sorim Technologies - Attendance Report' and expected content', async ({ page }) => {
  const response = await page.goto(`${baseUrl}/`);
  expect(response).not.toBeNull();
  expect(response!.status()).toBeLessThan(500);
  await expect(page.locator('text=Sorim Technologies - Attendance Report')).toBeVisible();
  await expect(page.locator('text=Loading...')).toBeVisible();
  await expect(page.locator('text=Are you sure you want to send report?')).toBeVisible();
  await expect(page.locator('table')).toBeVisible();
  await expect(page.locator('text=Date')).toBeVisible();
  await expect(page.locator('text=Type')).toBeVisible();
  await expect(page.locator('text=Summary')).toBeVisible();
});
