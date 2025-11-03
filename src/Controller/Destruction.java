package Controller;

	import Model.Dimension2D;
	import Model.Point2D;
	import Model.Actor;

	public class Destruction {

		protected Actor a1;
		protected Actor a2;
		public boolean isDestruction;

		public Destruction(Actor car1, Actor car2) {
			this.a1 = car1;
			this.a2 = car2;
			this.isDestruction = detectDestruction();
		}

		
	    public boolean detectDestruction() {
	        Point2D p1 = a1.getPosition();
	        Dimension2D d1 = a1.getSize();

	        Point2D     p2 = a2.getPosition();
	        Dimension2D d2 = a2.getSize();

	        if(p1.getY() + d1.getHeight() <  p2.getY() || p1.getY() > p2.getY() + d2.getHeight())
	            return false;

	        return !(p1.getX() + d1.getWidth() < p2.getX()) && !(p1.getX() > p2.getX() + d2.getWidth());
	    }


		public Actor evaluate() {
			
			
			Point2D positionActor1 = this.a1.getPosition();
			Point2D positionActor2 = this.a2.getPosition();

			Actor winnerCar = null;
			if (positionActor1.getX() > positionActor2.getX()) {
				winnerCar = this.a1;
				//this.car1.setCrunched();
			} else {
				winnerCar = this.a2;
				//this.car2.setCrunched();
			}
			
			return winnerCar;
		}


		public Actor evaluateLoser() {
			Actor winner = this.evaluate();
			if (this.a1.equals(winner)) {
				return this.a2;
			}
			return this.a1;
		}
	}