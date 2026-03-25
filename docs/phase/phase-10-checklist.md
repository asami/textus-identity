# Phase 10 Checklist

- TI-01 textus-identity subsystem contract freeze
  - Status: DONE
  - Evidence:
    - `docs/journal/2026/03/ti-01-contract-freeze-2026-03-26.md`
    - `src/main/cozy/textus-identity-subsystem.cml`
  - Decision:
    - `textus-identity` is currently the minimal Subsystem shape with exactly
      one used Component: `textus-user-account`
    - Component reference is versioned CAR-based
    - initial SAR shape is descriptor-only unless runtime requires more

- TI-02 textus-identity runtime integration
  - Status: DONE
  - Evidence:
    - `docs/journal/2026/03/ti-02-handoff-2026-03-26.md`
    - `src/main/cozy/textus-identity-subsystem.cml`
    - `/Users/asami/src/dev2025/cloud-native-component-framework/src/main/scala/org/goldenport/cncf/subsystem/TextusIdentitySubsystemFactory.scala`
    - `/Users/asami/src/dev2025/cloud-native-component-framework/src/main/scala/org/goldenport/cncf/subsystem/TextusIdentitySubsystemDescriptor.scala`
    - `/Users/asami/src/dev2025/cloud-native-component-framework/src/test/scala/org/goldenport/cncf/subsystem/TextusIdentitySubsystemFactorySpec.scala`
  - Target:
    - descriptor/SAR loading plus CAR/repository resolution and stable
      subsystem introspection surfaces
