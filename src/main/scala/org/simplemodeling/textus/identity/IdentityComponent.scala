package org.simplemodeling.textus.identity

import cats.syntax.all.*
import org.goldenport.Consequence
import org.goldenport.protocol.Protocol
import org.goldenport.protocol.Request
import org.goldenport.protocol.handler.ProtocolHandler
import org.goldenport.protocol.operation.OperationRequest
import org.goldenport.protocol.operation.OperationResponse
import org.goldenport.protocol.spec as spec
import org.goldenport.cncf.action.{Action, ActionCall, CommandAction, FunctionalActionCall, QueryAction}
import org.goldenport.cncf.component.{Component, ComponentCreate, ComponentId, ComponentInstanceId}
import org.goldenport.cncf.unitofwork.ExecUowM
import org.goldenport.cncf.unitofwork.UnitOfWork.uowmNotImplemented

/*
 * @since   Mar. 26, 2026
 * @author  ASAMI, Tomoharu
 */
class IdentityComponent() extends Component

object IdentityComponent {
  val name: String = "Identity"
  val componentId: ComponentId = ComponentId(name)

  abstract class Factory extends Component.Factory {
    type IdentityServiceFactory = IdentityComponent.IdentityServiceFactory
    val IdentityService = IdentityComponent.IdentityService

    val Identity: IdentityServiceFactory = new IdentityServiceFactory {
      override def createRegisterIdentityActionCall(
        core: ActionCall.Core,
        action: IdentityService.RegisterIdentityCommand
      ): IdentityService.RegisterIdentityActionCall =
        IdentityService.RegisterIdentityActionCall(core, action)

      override def createAuthenticateIdentityActionCall(
        core: ActionCall.Core,
        action: IdentityService.AuthenticateIdentityCommand
      ): IdentityService.AuthenticateIdentityActionCall =
        IdentityService.AuthenticateIdentityActionCall(core, action)

      override def createGetIdentityProfileActionCall(
        core: ActionCall.Core,
        action: IdentityService.GetIdentityProfileCommand
      ): IdentityService.GetIdentityProfileActionCall =
        IdentityService.GetIdentityProfileActionCall(core, action)

      override def createFindIdentityByLoginIdActionCall(
        core: ActionCall.Core,
        action: IdentityService.FindIdentityByLoginIdCommand
      ): IdentityService.FindIdentityByLoginIdActionCall =
        IdentityService.FindIdentityByLoginIdActionCall(core, action)
    }

    protected def create_Components(params: ComponentCreate): Vector[Component] =
      Vector(IdentityComponent())

    protected def create_Core(
      params: ComponentCreate,
      comp: Component
    ): Component.Core = {
      val service = spec.ServiceDefinition(
        name = "Identity",
        operations = spec.OperationDefinitionGroup(
          operations = cats.data.NonEmptyVector.of(
            IdentityService.RegisterIdentityOperation,
            IdentityService.AuthenticateIdentityOperation,
            IdentityService.GetIdentityProfileOperation,
            IdentityService.FindIdentityByLoginIdOperation
          )
        )
      )
      val protocol = Protocol(
        services = spec.ServiceDefinitionGroup(services = Vector(service)),
        handler = ProtocolHandler.default
      )
      val instanceid = ComponentInstanceId.default(componentId)
      Component.Core.create(
        name,
        componentId,
        instanceid,
        protocol,
        this
      )
    }
  }

  abstract class IdentityServiceFactory {
    def createRegisterIdentityActionCall(
      core: ActionCall.Core,
      action: IdentityService.RegisterIdentityCommand
    ): IdentityService.RegisterIdentityActionCall

    def createAuthenticateIdentityActionCall(
      core: ActionCall.Core,
      action: IdentityService.AuthenticateIdentityCommand
    ): IdentityService.AuthenticateIdentityActionCall

    def createGetIdentityProfileActionCall(
      core: ActionCall.Core,
      action: IdentityService.GetIdentityProfileCommand
    ): IdentityService.GetIdentityProfileActionCall

    def createFindIdentityByLoginIdActionCall(
      core: ActionCall.Core,
      action: IdentityService.FindIdentityByLoginIdCommand
    ): IdentityService.FindIdentityByLoginIdActionCall
  }

  object IdentityService extends spec.ServiceDefinition {
    val specification = spec.ServiceDefinition.Specification.Builder("Identity")
      .summary("Identity-facing operations for the textus-identity subsystem.")
      .description("Identity-facing operations for the textus-identity subsystem.")
      .operation(RegisterIdentityOperation)
      .operation(AuthenticateIdentityOperation)
      .operation(GetIdentityProfileOperation)
      .operation(FindIdentityByLoginIdOperation)
      .build()

    object RegisterIdentityOperation extends spec.OperationDefinition {
      val specification = spec.OperationDefinition.Specification.Builder("registerIdentity")
        .copy(content = org.simplemodeling.model.value.BaseContent.Builder("registerIdentity")
          .summary("Registers an identity by delegating to the user-account subsystem.")
          .description("Registers an identity by delegating to the user-account subsystem."))
        .build()

      override def createOperationRequest(req: Request): Consequence[RegisterIdentityCommand] =
        RegisterIdentityCommand.create(req)
    }

    final case class RegisterIdentityCommand(
      request: Request,
      record: org.goldenport.record.Record
    ) extends CommandAction() {
      override def createCall(core: ActionCall.Core): ActionCall =
        core.getFactory[IdentityComponent.Factory] match {
          case Some(factory) => factory.Identity.createRegisterIdentityActionCall(core, this)
          case None => RegisterIdentityActionCall(core, this)
        }
    }

    object RegisterIdentityCommand {
      def create(request: Request): Consequence[RegisterIdentityCommand] =
        Consequence.success(request.toRecord).map(RegisterIdentityCommand(request, _))
    }

    abstract class RegisterIdentityActionCall() extends FunctionalActionCall
    object RegisterIdentityActionCall {
      case class Instance(
        core: ActionCall.Core,
        override val action: RegisterIdentityCommand
      ) extends RegisterIdentityActionCall {
        protected def build_Program: ExecUowM[OperationResponse] =
          for {
            _ <- uowmNotImplemented[org.goldenport.cncf.unitofwork.UnitOfWorkOp, Unit]
          } yield OperationResponse.void
      }

      def apply(
        core: ActionCall.Core,
        action: RegisterIdentityCommand
      ): RegisterIdentityActionCall =
        Instance(core, action)
    }

    object AuthenticateIdentityOperation extends spec.OperationDefinition {
      val specification = spec.OperationDefinition.Specification.Builder("authenticateIdentity")
        .copy(content = org.simplemodeling.model.value.BaseContent.Builder("authenticateIdentity")
          .summary("Authenticates an identity through the delegated user-account component.")
          .description("Authenticates an identity through the delegated user-account component."))
        .build()

      override def createOperationRequest(req: Request): Consequence[AuthenticateIdentityCommand] =
        AuthenticateIdentityCommand.create(req)
    }

    final case class AuthenticateIdentityCommand(
      request: Request,
      record: org.goldenport.record.Record
    ) extends CommandAction() {
      override def createCall(core: ActionCall.Core): ActionCall =
        core.getFactory[IdentityComponent.Factory] match {
          case Some(factory) => factory.Identity.createAuthenticateIdentityActionCall(core, this)
          case None => AuthenticateIdentityActionCall(core, this)
        }
    }

    object AuthenticateIdentityCommand {
      def create(request: Request): Consequence[AuthenticateIdentityCommand] =
        Consequence.success(request.toRecord).map(AuthenticateIdentityCommand(request, _))
    }

    abstract class AuthenticateIdentityActionCall() extends FunctionalActionCall
    object AuthenticateIdentityActionCall {
      case class Instance(
        core: ActionCall.Core,
        override val action: AuthenticateIdentityCommand
      ) extends AuthenticateIdentityActionCall {
        protected def build_Program: ExecUowM[OperationResponse] =
          for {
            _ <- uowmNotImplemented[org.goldenport.cncf.unitofwork.UnitOfWorkOp, Unit]
          } yield OperationResponse.void
      }

      def apply(
        core: ActionCall.Core,
        action: AuthenticateIdentityCommand
      ): AuthenticateIdentityActionCall =
        Instance(core, action)
    }

    object GetIdentityProfileOperation extends spec.OperationDefinition {
      val specification = spec.OperationDefinition.Specification.Builder("getIdentityProfile")
        .copy(content = org.simplemodeling.model.value.BaseContent.Builder("getIdentityProfile")
          .summary("Returns the caller-visible identity projection.")
          .description("Returns the caller-visible identity projection."))
        .build()

      override def createOperationRequest(req: Request): Consequence[GetIdentityProfileCommand] =
        GetIdentityProfileCommand.create(req)
    }

    final case class GetIdentityProfileCommand(
      request: Request,
      record: org.goldenport.record.Record
    ) extends QueryAction() {
      override def createCall(core: ActionCall.Core): ActionCall =
        core.getFactory[IdentityComponent.Factory] match {
          case Some(factory) => factory.Identity.createGetIdentityProfileActionCall(core, this)
          case None => GetIdentityProfileActionCall(core, this)
        }
    }

    object GetIdentityProfileCommand {
      def create(request: Request): Consequence[GetIdentityProfileCommand] =
        Consequence.success(request.toRecord).map(GetIdentityProfileCommand(request, _))
    }

    abstract class GetIdentityProfileActionCall() extends FunctionalActionCall
    object GetIdentityProfileActionCall {
      case class Instance(
        core: ActionCall.Core,
        override val action: GetIdentityProfileCommand
      ) extends GetIdentityProfileActionCall {
        protected def build_Program: ExecUowM[OperationResponse] =
          for {
            _ <- uowmNotImplemented[org.goldenport.cncf.unitofwork.UnitOfWorkOp, Unit]
          } yield OperationResponse.void
      }

      def apply(
        core: ActionCall.Core,
        action: GetIdentityProfileCommand
      ): GetIdentityProfileActionCall =
        Instance(core, action)
    }

    object FindIdentityByLoginIdOperation extends spec.OperationDefinition {
      val specification = spec.OperationDefinition.Specification.Builder("findIdentityByLoginId")
        .copy(content = org.simplemodeling.model.value.BaseContent.Builder("findIdentityByLoginId")
          .summary("Resolves an identity projection from a login identifier.")
          .description("Resolves an identity projection from a login identifier."))
        .build()

      override def createOperationRequest(req: Request): Consequence[FindIdentityByLoginIdCommand] =
        FindIdentityByLoginIdCommand.create(req)
    }

    final case class FindIdentityByLoginIdCommand(
      request: Request,
      record: org.goldenport.record.Record
    ) extends QueryAction() {
      override def createCall(core: ActionCall.Core): ActionCall =
        core.getFactory[IdentityComponent.Factory] match {
          case Some(factory) => factory.Identity.createFindIdentityByLoginIdActionCall(core, this)
          case None => FindIdentityByLoginIdActionCall(core, this)
        }
    }

    object FindIdentityByLoginIdCommand {
      def create(request: Request): Consequence[FindIdentityByLoginIdCommand] =
        Consequence.success(request.toRecord).map(FindIdentityByLoginIdCommand(request, _))
    }

    abstract class FindIdentityByLoginIdActionCall() extends FunctionalActionCall
    object FindIdentityByLoginIdActionCall {
      case class Instance(
        core: ActionCall.Core,
        override val action: FindIdentityByLoginIdCommand
      ) extends FindIdentityByLoginIdActionCall {
        protected def build_Program: ExecUowM[OperationResponse] =
          for {
            _ <- uowmNotImplemented[org.goldenport.cncf.unitofwork.UnitOfWorkOp, Unit]
          } yield OperationResponse.void
      }

      def apply(
        core: ActionCall.Core,
        action: FindIdentityByLoginIdCommand
      ): FindIdentityByLoginIdActionCall =
        Instance(core, action)
    }
  }
}
