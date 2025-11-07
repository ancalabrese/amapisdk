/* Copyright 2022 Google LLC
 *
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 *
 *     https://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 */
package com.amapi.extensibility.demo.customapp

import android.content.Context
import androidx.compose.ui.test.assertIsDisplayed
import androidx.compose.ui.test.junit4.createAndroidComposeRule
import androidx.compose.ui.test.onNodeWithTag
import androidx.compose.ui.test.onNodeWithText
import androidx.compose.ui.test.performClick
import androidx.compose.ui.test.performTextInput
import androidx.test.core.app.ApplicationProvider
import androidx.test.espresso.IdlingRegistry
import androidx.test.ext.junit.runners.AndroidJUnit4
import com.amapi.extensibility.demo.R
import com.amapi.extensibility.demo.util.TestUtil.getString
import java.io.File
import java.io.FileOutputStream
import kotlinx.coroutines.test.runTest
import org.junit.After
import org.junit.Before
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith
import com.amapi.extensibility.demo.util.AppIdlingResource

@RunWith(AndroidJUnit4::class)
class CustomAppActivityTest {

  @get:Rule val composeTestRule = createAndroidComposeRule<CustomAppActivity>()

  @Before
  fun registerIdlingResource() {
    IdlingRegistry.getInstance().register(AppIdlingResource.getIdlingResource())
  }

  @After
  fun unregisterIdlingResource() {
    IdlingRegistry.getInstance().unregister(AppIdlingResource.getIdlingResource())
  }

  @Test
  fun issueInstallCustomAppCommand_unImplemented_showErrorInfoCard() = runTest {
    createTestApkFile(TEST_APK_FILE_NAME)

    // Enter package name for install command
    composeTestRule.onNodeWithTag(OPERATION_PACKAGE_NAME).performTextInput(PACKAGE_NAME)
    composeTestRule.onNodeWithText(composeTestRule.getString(R.string.install_app)).performClick()
    composeTestRule.waitForIdle()
    assertInfoCardAppear(UNIMPLEMENTED)
  }

  @Test
  fun issueUninstallCustomAppCommand_unImplemented_showErrorInfoCard() = runTest {
    // Enter package name for uninstall command
    composeTestRule.onNodeWithTag(OPERATION_PACKAGE_NAME).performTextInput(PACKAGE_NAME)
    composeTestRule.onNodeWithText(composeTestRule.getString(R.string.uninstall_app)).performClick()
    composeTestRule.waitForIdle()
    assertInfoCardAppear(UNIMPLEMENTED)
  }

  private fun assertInfoCardAppear(expectedText: String) {
    composeTestRule.onNodeWithText(expectedText, substring = true).assertIsDisplayed()
  }

  private fun createTestApkFile(fileName: String) {
    val context: Context = ApplicationProvider.getApplicationContext()
    val cacheDir = context.cacheDir
    val subDir = File(cacheDir, PACKAGE_INSTALLER_PATH)
    subDir.mkdirs()
    val file = File(subDir, fileName)
    file.createNewFile()
    FileOutputStream(file).use { it.write("This is a test apk file.".toByteArray()) }
  }

  private companion object {
    const val PACKAGE_NAME = "androidx.compose.material.catalog"
    const val TEST_APK_FILE_NAME = "androidx.compose.material.catalog.apk"
    const val PACKAGE_INSTALLER_PATH = "com.google.android.managementapi/customapp/apks"
    const val OPERATION_PACKAGE_NAME = "operation_package_name"
    const val UNIMPLEMENTED = "UNIMPLEMENTED"
  }
}
