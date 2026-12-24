package com.turbovault

import com.facebook.react.BaseReactPackage
import com.facebook.react.bridge.NativeModule
import com.facebook.react.bridge.ReactApplicationContext
import com.facebook.react.module.model.ReactModuleInfo
import com.facebook.react.module.model.ReactModuleInfoProvider
import com.turbovault.biometrics.BiometricsModule

class TurboVaultPackage : BaseReactPackage() {
  // To add a new TurboModule, add one entry here: name -> factory.
  private val modules: Map<String, (ReactApplicationContext) -> NativeModule> = mapOf(
    BiometricsModule.NAME to { ctx -> BiometricsModule(ctx) },
  )

  override fun getModule(name: String, reactContext: ReactApplicationContext): NativeModule? =
    modules[name]?.invoke(reactContext)

  override fun getReactModuleInfoProvider() = ReactModuleInfoProvider {
    modules.keys.associateWith { name ->
      ReactModuleInfo(
        name = name,
        className = name,
        canOverrideExistingModule = false,
        needsEagerInit = false,
        isCxxModule = false,
        isTurboModule = true
      )
    }
  }
}
