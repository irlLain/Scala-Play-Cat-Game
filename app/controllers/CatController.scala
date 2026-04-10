package controllers

import javax.inject.*
import play.api.mvc.*

@Singleton
class CatController @Inject()(val controllerComponents: ControllerComponents) extends BaseController {

  def index() = Action { implicit request: Request[AnyContent] =>
    Ok(views.html.index())
  }
}
