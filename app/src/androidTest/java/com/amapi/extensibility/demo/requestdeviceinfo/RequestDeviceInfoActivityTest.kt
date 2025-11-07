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
package com.amapi.extensibility.demo.requestdeviceinfo

import androidx.compose.ui.test.assertIsDisplayed
import androidx.compose.ui.test.junit4.createAndroidComposeRule
import androidx.compose.ui.test.onNodeWithTag
import androidx.compose.ui.test.onNodeWithText
import androidx.compose.ui.test.performClick
import androidx.compose.ui.test.performTextInput
import androidx.test.espresso.IdlingRegistry
import androidx.test.ext.junit.runners.AndroidJUnit4
import com.amapi.extensibility.demo.R
import com.amapi.extensibility.demo.util.TestUtil.getString
import com.amapi.extensibility.demo.util.AppIdlingResource
import kotlinx.coroutines.test.runTest
import org.junit.After
import org.junit.Before
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith

@RunWith(AndroidJUnit4::class)
class RequestDeviceInfoActivityTest {

  @get:Rule val composeTestRule = createAndroidComposeRule<RequestDeviceInfoActivity>()

  @Before
  fun registerIdlingResource() {
    IdlingRegistry.getInstance().register(AppIdlingResource.getIdlingResource())
  }

  @After
  fun unregisterIdlingResource() {
    IdlingRegistry.getInstance().unregister(AppIdlingResource.getIdlingResource())
  }

  @Test
  fun issueRequestDeviceInfoCommand_unImplemented_showErrorInfoCard() = runTest {
    // Enter device info type for request device info command
    composeTestRule
      .onNodeWithTag(RequestDeviceInfoActivity.DEVICE_INFO_TAG)
      .performTextInput(DEVICE_INFO_TYPE)
    composeTestRule
      .onNodeWithText(composeTestRule.getString(R.string.issue_request_device_info_command))
      .performClick()
    composeTestRule.waitForIdle()
    assertInfoCardAppear(UNIMPLEMENTED)
  }

  private fun assertInfoCardAppear(expectedText: String) {
    composeTestRule.onNodeWithText(expectedText, substring = true).assertIsDisplayed()
  }

  private companion object {
    const val DEVICE_INFO_TYPE = "EID"
    const val UNIMPLEMENTED = "UNIMPLEMENTED"
  }
}
