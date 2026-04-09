# Phase 10 Checklist

- TI-01 textus-identity subsystem contract freeze
  - Status: DONE
  - Evidence:
    - `docs/journal/2026/03/ti-01-contract-freeze-2026-03-26.md`
    - `subsystem-descriptor.yaml`
  - Decision:
    - `textus-identity` is currently the minimal Subsystem shape with exactly
      one used Component: `textus-user-account`
    - Component reference is versioned CAR-based
    - initial SAR shape is descriptor-only unless runtime requires more
    - production distribution target is a remote repository-resolved versioned
      subsystem artifact, not local `component.d`

- TI-02 textus-identity runtime integration
  - Status: DONE
  - Evidence:
    - `docs/journal/2026/03/ti-02-handoff-2026-03-26.md`
    - `subsystem-descriptor.yaml`
    - `build.sbt`
    - `/Users/asami/src/dev2025/cloud-native-component-framework/src/main/scala/org/goldenport/cncf/subsystem/GenericSubsystemFactory.scala`
    - `/Users/asami/src/dev2025/cloud-native-component-framework/src/main/scala/org/goldenport/cncf/subsystem/SubsystemFactory.scala`
    - `/Users/asami/src/dev2025/cloud-native-component-framework/src/main/scala/org/goldenport/cncf/component/repository/ComponentRepository.scala`
    - `/Users/asami/src/dev2025/cloud-native-component-framework/src/test/scala/org/goldenport/cncf/subsystem/GenericSubsystemFactorySpec.scala`
  - Target:
    - descriptor/SAR loading plus CAR/repository resolution and stable
      subsystem introspection surfaces
    - current local verification may use `component.d`, but startup selects
      the target subsystem explicitly
  - Verification:
    - `sbt --batch cozyBuildSAR`
    - output: `target/textus-identity-0.1.0-SNAPSHOT.sar`
    - `sbt --batch "runMain org.goldenport.cncf.CncfMain command meta.help --cncf.config.file=/tmp/textus-identity-component-repo-only.conf --no-default-components"`
    - result: `name: textus-identity`, `children: - UserAccount`
