package org.simplemodeling.textus.identity.impl

import org.goldenport.Consequence
import org.goldenport.protocol.{Property, Request}
import org.goldenport.protocol.operation.OperationResponse
import org.goldenport.cncf.action.{Action, ActionCall, ProcedureActionCall}
import org.goldenport.cncf.unitofwork.ExecUowM
import org.simplemodeling.textus.identity.IdentityComponent

/*
 * @since   Mar. 26, 2026
 * @author  ASAMI, Tomoharu
 */
object IdentityComponentFactory extends IdentityComponent.Factory {
  override val Identity = new IdentityServiceFactory() {
    override def createRegisterIdentityActionCall(
      core: ActionCall.Core,
      action: IdentityService.RegisterIdentityCommand
    ): IdentityService.RegisterIdentityActionCall =
      RegisterIdentityActionCall(core, action)

    override def createAuthenticateIdentityActionCall(
      core: ActionCall.Core,
      action: IdentityService.AuthenticateIdentityCommand
    ): IdentityService.AuthenticateIdentityActionCall =
      AuthenticateIdentityActionCall(core, action)

    override def createGetIdentityProfileActionCall(
      core: ActionCall.Core,
      action: IdentityService.GetIdentityProfileCommand
    ): IdentityService.GetIdentityProfileActionCall =
      GetIdentityProfileActionCall(core, action)

    override def createFindIdentityByLoginIdActionCall(
      core: ActionCall.Core,
      action: IdentityService.FindIdentityByLoginIdCommand
    ): IdentityService.FindIdentityByLoginIdActionCall =
      FindIdentityByLoginIdActionCall(core, action)
  }

  private final case class RegisterIdentityActionCall(
    core: ActionCall.Core,
    override val action: IdentityService.RegisterIdentityCommand
  ) extends IdentityService.RegisterIdentityActionCall() {
    protected def build_Program: ExecUowM[OperationResponse] =
      exec_from(
        _delegate(
          core = core,
          request = action.request,
          service = "User",
          operation = "provisionalRegistration"
        )
      )
  }

  private final case class AuthenticateIdentityActionCall(
    core: ActionCall.Core,
    override val action: IdentityService.AuthenticateIdentityCommand
  ) extends IdentityService.AuthenticateIdentityActionCall() {
    protected def build_Program: ExecUowM[OperationResponse] =
      exec_from(
        _delegate(
          core = core,
          request = action.request,
          service = "User",
          operation = "login"
        )
      )
  }

  private final case class GetIdentityProfileActionCall(
    core: ActionCall.Core,
    override val action: IdentityService.GetIdentityProfileCommand
  ) extends IdentityService.GetIdentityProfileActionCall() {
    protected def build_Program: ExecUowM[OperationResponse] =
      exec_from(
        _delegate(
          core = core,
          request = action.request,
          service = "User",
          operation = "getMyAccount"
        )
      )
  }

  private final case class FindIdentityByLoginIdActionCall(
    core: ActionCall.Core,
    override val action: IdentityService.FindIdentityByLoginIdCommand
  ) extends IdentityService.FindIdentityByLoginIdActionCall() {
    protected def build_Program: ExecUowM[OperationResponse] =
      exec_from(
        _delegate(
          core = core,
          request = action.request,
          service = "Management",
          operation = "listUserAccounts"
        )
      )
  }

  private def _delegate(
    core: ActionCall.Core,
    request: Request,
    service: String,
    operation: String
  ): Consequence[OperationResponse] =
    _find_user_account_component(core).flatMap { component =>
      val forwarded = Request(
        component = Some(component.name),
        service = Some(service),
        operation = operation,
        arguments = request.arguments,
        switches = request.switches,
        properties = _normalize_properties(request.properties)
      )
      component.logic.makeOperationRequest(forwarded).flatMap {
        case action: Action =>
          component.logic.executeAction(action, core.executionContext)
        case other =>
          Consequence.failure(s"forwarded request must be an Action: ${other.getClass.getName}")
      }
    }

  private def _find_user_account_component(
    core: ActionCall.Core
  ): Consequence[org.goldenport.cncf.component.Component] =
    core.component.flatMap(_.subsystem).flatMap { subsystem =>
      subsystem.components.find(_.name.equalsIgnoreCase("UserAccount"))
    } match {
      case Some(component) => Consequence.success(component)
      case None => Consequence.failure("UserAccount component not found in subsystem")
    }

  private def _normalize_properties(
    properties: List[Property]
  ): List[Property] =
    properties.map {
      case Property(name, value, description) if name.equalsIgnoreCase("loginId") =>
        Property("email", value, description)
      case other =>
        other
    }
}
