# Upstream sources for December 2026 adaptations

- Author: NullCode1337 <contact.nullcode@proton.me>
  - Commit: https://github.com/K90PM-Development/android_device_xiaomi_sm8850-common/commit/adcba2d998cea6eac418600f4b99d546f1ce3fd9
  - Subject: sm8850-common: parts: Require FEATURE_TELEPHONY_EUICC for eSIM settings

Adaptations: preserve local product configuration; gate existing eSIM interfaces;
use the current camera classes2 layout and callback registers.
4K120 includes the subsequent slow-motion compatibility fix.
Device validation of camera modes is still required.
