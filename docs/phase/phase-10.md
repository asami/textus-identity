# Phase 10

## Work Items

- [x] TI-01 textus-identity subsystem contract freeze
  - [x] Subsystem/component responsibility boundary fixed
  - [x] Minimal single-component subsystem shape fixed
  - [x] CAR coordinate and SAR packaging direction fixed
  - [x] Canonical subsystem descriptor added
- [x] TI-02 textus-identity runtime integration
  - [x] Descriptor/SAR loading path for the minimal subsystem
  - [x] CAR repository resolution plus development override
  - [x] Stable subsystem membership visibility in meta/projection/help
  - [x] Local `component.d` verification path clarified as test-only staging

## Notes

- TI-01 is frozen against the completed `textus-user-account` baseline.
- TI-02 is realized as a descriptor-first minimal Subsystem containing only
  `textus-user-account`; runtime hookup lives in CNCF.
- Production distribution is repository-first. Local `component.d` staging is
  only for development and verification.
- Current runtime startup may explicitly name the target subsystem; future
  runtime should resolve versioned subsystem artifacts such as
  `textus-identity-1.0.2` from a remote component repository.
- CAR/SAR local packaging and local repository bootstrap are closed. Remote
  repository specification and acquisition remain deferred work.
