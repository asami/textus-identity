# TI-01 Contract Freeze (2026-03-26)

Status: DONE
Date: 2026-03-26
Owner: textus-identity

## Scope

Frozen minimal-subsystem contract for `textus-identity` on top of the
completed `textus-user-account` component baseline.

## Subsystem Boundary

`textus-identity` is a subsystem composition boundary. In the current slice it
owns:

- subsystem naming and descriptor identity
- declaration of the used component set
- component acquisition/configuration policy
- future extension point for broader identity composition

`textus-identity` does not reimplement internal account lifecycle logic.
`textus-user-account` remains the source of truth for:

- user-account entity and credential state
- account lifecycle and verification behavior
- persistence, events, and projections
- component-local runtime implementation

No subsystem-owned identity operations are frozen in TI-01.
The current contract freezes the minimal executable Subsystem shape first:
one Subsystem descriptor that references one Component.

## Integration Contract with `textus-user-account`

### Required dependency

- Component artifact: `textus-user-account`
- Dependency role: sole used Component in the minimal `textus-identity`
  Subsystem slice
- Packaging identity: versioned CAR artifact

### Coordinate requirements

- The subsystem descriptor must declare `textus-user-account` via a
  versioned CAR coordinate.
- The coordinate model should follow Maven-style identity semantics, e.g.
  `org.simplemodeling.car:textus-user-account:<version>`.
- The exact syntax may follow the actual accepted runtime grammar, but the
  meaning must remain equivalent to the coordinate above.

### Resolution requirements

- Normal resolution is repository-based CAR acquisition.
- The design target repository class is a remote component repository such as
  `component.simplemodeling.org`.
- Development-time execution may override the repository lookup through an
  explicit external parameter pointing to a development CAR source/location.
- The development override is operational configuration, not part of the
  subsystem identity itself.
- Local `component.d` placement is allowed only as a development/test
  repository fixture.

## Packaging Policy

- `textus-identity` is packaged as SAR.
- The initial practical SAR shape is descriptor-only.
- A single descriptor file in the SAR is the expected minimal form unless
  runtime constraints require additional metadata files.
- CAR bundling inside SAR is not required for the current contract.
- The intended steady-state distribution shape is a versioned subsystem
  artifact such as `textus-identity-1.0.2`.

## Canonical Declaration Example

The canonical executable example is
`subsystem-descriptor.yaml`.

It expresses:

- minimal subsystem identity
- explicit single-component dependency on `textus-user-account`
- versioned component reference
- descriptor-first subsystem realization without CML

## Invalid Cases

The following are invalid under TI-01:

1. Defining `textus-identity` without an explicit reference to
   `textus-user-account`.
2. Expanding the current minimal slice to multiple Components.
3. Hardcoding only local development directories as the steady-state component
   resolution model.
4. Treating local `component.d` placement as the production distribution
   contract.
5. Requiring bundled CAR contents inside SAR for the minimal shape without a
   confirmed runtime constraint.
6. Treating provider/session/token features as required for the minimal
   subsystem realization.

## TI-02 Handoff

TI-02 should implement the runtime path that loads the descriptor/SAR,
resolves the versioned `textus-user-account` CAR through repository or
development override, and exposes the resulting single-component subsystem
deterministically through runtime introspection. In the current slice, local
verification may stage artifacts in `component.d`, but runtime startup should
name the target subsystem explicitly. The long-term target is versioned
subsystem acquisition from a remote component repository.
