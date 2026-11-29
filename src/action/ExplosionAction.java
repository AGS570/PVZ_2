package action;

import java.util.ArrayList;

import logic.DeathCause;
import logic.GameWorld;
import logic.Position;
import utils.Utilidades;
import utils.Utilidades.EQUIPOS;

public class ExplosionAction implements GameAction{

	private Position p ;
	protected int damage;
	public ExplosionAction(Position position, int damage) {
		// TODO Auto-generated constructor stub
		p = position;
		this.damage = damage;
	}

	@Override
	public void execute(GameWorld game) {
		// TODO Auto-generated method stub
		this.attackExplosionRange(game, p);
	}

	protected void attackExplosionRange(GameWorld game, Position pos) {
		ArrayList<Position> lp= new ArrayList<Position>();
		
		lp = pos.targetPosition();
		
		for(int i =0; i  < lp.size();i++) {
			this.doDamage(game, lp.get(i));
		}
	}
	
	protected void doDamage(GameWorld game, Position nPos) {
		// TODO Auto-generated method stub
		game.ReceiveDamage(nPos, damage,DeathCause.EXPLOSION);
	}

	
}

