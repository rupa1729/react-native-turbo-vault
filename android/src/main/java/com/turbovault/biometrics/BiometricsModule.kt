package com.turbovault.biometrics

import android.util.Log
import androidx.biometric.BiometricManager
import androidx.biometric.BiometricManager.Authenticators.BIOMETRIC_STRONG
import androidx.biometric.BiometricManager.Authenticators.DEVICE_CREDENTIAL
import androidx.biometric.BiometricPrompt
import androidx.core.content.ContextCompat
import androidx.fragment.app.FragmentActivity
import com.facebook.react.bridge.Promise
import com.facebook.react.bridge.ReactApplicationContext
import com.facebook.react.bridge.UiThreadUtil
import com.facebook.react.module.annotations.ReactModule
import com.turbovault.NativeBiometricsSpec

@ReactModule(name = BiometricsModule.NAME)
class BiometricsModule(private val reactContext: ReactApplicationContext) :
  NativeBiometricsSpec(reactContext) {

  private val authenticators = BIOMETRIC_STRONG or DEVICE_CREDENTIAL

  override fun getName(): String = NAME

  override fun isBiometricAvailable(): Boolean {
    val result = BiometricManager.from(reactContext).canAuthenticate(authenticators)
    Log.d(TAG, "isBiometricAvailable: canAuthenticate=$result (success=${BiometricManager.BIOMETRIC_SUCCESS})")
    return result == BiometricManager.BIOMETRIC_SUCCESS
  }

  override fun authenticate(title: String, subtitle: String, promise: Promise) {
    Log.d(TAG, "authenticate: called")
    val activity = reactContext.currentActivity as? FragmentActivity
    if (activity == null) {
      Log.e(TAG, "authenticate: current activity is null or not a FragmentActivity")
      promise.reject("NO_ACTIVITY", "Current activity is unavailable or not a FragmentActivity")
      return
    }
    UiThreadUtil.runOnUiThread {
      Log.d(TAG, "authenticate: showing prompt on UI thread")
      val executor = ContextCompat.getMainExecutor(activity)
      val callback = object : BiometricPrompt.AuthenticationCallback() {
        override fun onAuthenticationSucceeded(result: BiometricPrompt.AuthenticationResult) {
          Log.d(TAG, "authenticate: succeeded")
          promise.resolve(true)
        }

        override fun onAuthenticationFailed() {
          Log.d(TAG, "authenticate: attempt not recognized (prompt stays open)")
        }

        override fun onAuthenticationError(errorCode: Int, errString: CharSequence) {
          Log.w(TAG, "authenticate: error code=$errorCode message=$errString")
          promise.reject("AUTHENTICATION_ERROR", errString.toString())
        }
      }
      val promptInfo = BiometricPrompt.PromptInfo.Builder()
        .setTitle(title)
        .setSubtitle(subtitle)
        .setAllowedAuthenticators(authenticators)
        .build()
      BiometricPrompt(activity, executor, callback).authenticate(promptInfo)
    }
  }

  companion object {
    const val NAME = NativeBiometricsSpec.NAME
    private const val TAG = "TurboVault.Biometrics"
  }
}
