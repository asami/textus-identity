package org.simplemodeling.textus.identity

package object entity {
  type EntityPersistent[E] = org.goldenport.cncf.entity.EntityPersistent[E]
  val EntityPersistent = org.goldenport.cncf.entity.EntityPersistent

  type EntityPersistentCreate[E] = org.goldenport.cncf.entity.EntityPersistentCreate[E]
  val EntityPersistentCreate = org.goldenport.cncf.entity.EntityPersistentCreate

  type EntityPersistentQuery[E] = org.goldenport.cncf.entity.EntityPersistentQuery[E]
  val EntityPersistentQuery = org.goldenport.cncf.entity.EntityPersistentQuery

  type EntityPersistentUpdate[E] = org.goldenport.cncf.entity.EntityPersistentUpdate[E]
  val EntityPersistentUpdate = org.goldenport.cncf.entity.EntityPersistentUpdate

  trait EntityPersistable extends org.goldenport.cncf.entity.EntityPersistable
  trait EntityPersistableCreate extends org.goldenport.cncf.entity.EntityPersistableCreate
  trait EntityPersistableQuery extends org.goldenport.cncf.entity.EntityPersistableQuery
  trait EntityPersistableUpdate extends org.goldenport.cncf.entity.EntityPersistableUpdate
}
