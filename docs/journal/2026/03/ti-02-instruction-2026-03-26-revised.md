# TI-02 Instruction Revised (Minimal Subsystem Realization for textus-identity)

status=ready
published_at=2026-03-26
owner=textus-identity
supersedes=/Users/asami/src/dev2026/textus-identity/docs/journal/2026/03/ti-02-instruction-2026-03-26.md

## Goal

Realize the minimal executable Subsystem configuration in CNCF.

At this stage, `textus-identity` is defined as a Subsystem that owns exactly
one Component: `textus-user-account`.

The implementation goal is not broad identity orchestration yet. The goal is
to establish the minimal Subsystem model and runtime connection path:

1. define the Subsystem in a descriptor file
2. declare `textus-user-account` as the used Component
3. connect that descriptor to CNCF
4. make the resulting Subsystem distributable as the smallest SAR shape
   containing only a descriptor file

## Primary Targets

- `/Users/asami/src/dev2026/textus-identity`
- `/Users/asami/src/dev2025/cloud-native-component-framework`

Reference component:

- `/Users/asami/src/dev2026/textus-user-account`

Conditional supporting repos:

- `/Users/asami/src/dev2026/sbt-cozy`
- `/Users/asami/src/dev2025/cozy`

Touch support repos only if the minimal Subsystem cannot be represented or
loaded with current grammar/packaging/runtime capabilities.

## Design Authority

This revised instruction changes the design target, not the value of already
implemented generic runtime mechanisms.

The design authority for this slice is:

- minimal Subsystem = one Subsystem descriptor + one referenced Component
- `textus-identity` currently references only `textus-user-account`
- Subsystem packaging is SAR
- the initial SAR shape is expected to contain only one descriptor file
- the referenced Component is identified as a versioned CAR artifact
- runtime resolution supports both:
  - repository-based artifact acquisition for normal use
  - external development parameter override for in-progress CAR use
- the steady-state distribution target is a versioned subsystem artifact such
  as `textus-identity-1.0.2` resolved from a remote component repository
- local `component.d` staging is a development/test repository fixture only
- in the current slice, subsystem startup may explicitly name the target
  subsystem instead of relying on repository auto-selection

## Reuse Policy

Implementation produced under the original TI-02 instruction remains valid
when it provides generic mechanism that is reusable for the revised design.

Examples of reusable implementation categories:

- generic subsystem bootstrap/loading infrastructure
- generic descriptor/CAR/SAR intake logic
- generic runtime/projection/meta visibility support
- generic component resolution hooks and configuration plumbing

Do not discard those mechanisms merely because the subsystem design target has
been narrowed.

## In-Scope

1. Minimal Subsystem descriptor design
- Define the smallest valid subsystem descriptor for `textus-identity`.
- Ensure it names exactly one used Component: `textus-user-account`.

2. SAR descriptor packaging
- Ensure the minimal Subsystem can be represented as SAR with only the
  descriptor file when possible.
- Add the smallest packaging/config support needed for that shape.

3. CAR coordinate declaration
- Define how the descriptor names the `textus-user-account` CAR with version.
- Keep the coordinate syntax deterministic and documented.

4. Development override path
- Define and implement the external parameter that points runtime to a
  development CAR or SAR source/location.
- Keep the override mechanism outside the descriptor's core identity.
- Document precedence between development override and repository resolution.

5. CNCF runtime hookup
- Make CNCF load the minimal Subsystem descriptor and resolve the referenced
  Component through the coordinate/override model.
- Allow local verification with artifacts staged in `component.d`.
- In the current slice, allow subsystem startup to be driven by explicit
  subsystem name or descriptor selection.
- Ensure resulting Subsystem introspection shows the resolved component
  membership deterministically.

6. Focused verification
- Prove that the minimal Subsystem loads and shows `textus-user-account`
  as its only Component.
- Prove that normal resolution and development override resolution both work,
  if both are implemented in this slice.

## Out of Scope

- Multi-component subsystem design.
- Identity-provider adapter integration.
- Session/token feature implementation.
- Rich subsystem-owned operation orchestration beyond what is required to
  prove minimal Subsystem realization.
- Bundling all dependent CARs into SAR unless the runtime forces it.
- Broad repository protocol/security implementation beyond minimal lookup
  requirements for this slice.
- Full automatic selection of the latest matching versioned subsystem artifact
  from a remote component repository.

## Suggested File Targets

`textus-identity`:

- `/Users/asami/src/dev2026/textus-identity/subsystem-descriptor.yaml`
- `/Users/asami/src/dev2026/textus-identity/src/main/resources/...` if a
  minimal runtime descriptor/config is needed
- `/Users/asami/src/dev2026/textus-identity/build.sbt` if SAR packaging or
  descriptor resource wiring is needed

`cloud-native-component-framework`:

- `/Users/asami/src/dev2025/cloud-native-component-framework/src/main/scala/org/goldenport/cncf/subsystem/...`
- `/Users/asami/src/dev2025/cloud-native-component-framework/src/main/scala/org/goldenport/cncf/component/repository/...`
- `/Users/asami/src/dev2025/cloud-native-component-framework/src/main/scala/org/goldenport/cncf/projection/...`
- relevant focused tests under `/Users/asami/src/dev2025/cloud-native-component-framework/src/test/scala/...`

`sbt-cozy` / `cozy` (conditional only):

- only if current descriptor grammar or SAR packaging cannot express the
  minimal shape above

## Required Deliverables

1. Minimal `textus-identity` Subsystem descriptor.
2. Frozen declaration that `textus-user-account` is the sole used Component in
   this slice.
3. Defined CAR coordinate contract for that Component reference.
4. Defined and implemented external development override parameter for CAR
   or SAR acquisition.
5. CNCF runtime path that loads the descriptor and resolves the referenced
   Component.
6. Focused validation results with exact commands.
7. Progress updates:
- `/Users/asami/src/dev2026/textus-identity/docs/phase/phase-10-checklist.md`
  - TI-02 `Status: DONE` when satisfied
- `/Users/asami/src/dev2026/textus-identity/docs/phase/phase-10.md`
  - TI-02 checkbox `[x]`
  - next active item updated accordingly
- `/Users/asami/src/dev2025/cloud-native-component-framework/docs/phase/phase-10-checklist.md`
  - TI-02 `Status: DONE`
- `/Users/asami/src/dev2025/cloud-native-component-framework/docs/phase/phase-10.md`
  - TI-02 checkbox `[x]`
  - next active item updated accordingly
8. Short handoff note describing what PX-01 should validate next.

## Definition of Done

TI-02 revised is DONE when:

1. `textus-identity` is realized as the minimal executable Subsystem shape.
2. The Subsystem descriptor declares exactly one used Component:
   `textus-user-account`.
3. The Component reference is expressed as a versioned CAR contract.
4. CNCF can connect the descriptor to actual Component loading.
5. An external development override parameter can redirect CAR or SAR
   acquisition for in-progress development use.
6. The resulting Subsystem structure is visible and deterministic in runtime
   introspection.
7. Phase 10 docs reflect TI-02 completion consistently.
