/*
 * N3v3rQu3st
 * Copyright (C) 2025
 */
package com.watabou.pixeldungeon.items.weapon.melee;

import com.watabou.pixeldungeon.actors.Char;
import com.watabou.pixeldungeon.actors.hero.Hero;
import com.watabou.pixeldungeon.actors.buffs.Buff;
import com.watabou.pixeldungeon.actors.buffs.Invisibility;
import com.watabou.pixeldungeon.effects.particles.ShadowParticle;
import com.watabou.pixeldungeon.items.weapon.melee.MeleeWeapon;
import com.watabou.pixeldungeon.sprites.ItemSpriteSheet;
import com.watabou.pixeldungeon.utils.GLog;
import com.watabou.utils.Random;

public class VoidBlade extends MeleeWeapon {

	public VoidBlade() {
		super( 2, 1f, 1f );
	}
	
	{
		name = "void blade";
		image = ItemSpriteSheet.SWORD;
		
		STR = 9;
		
		unique = true;
	}
	
	@Override
	public void proc( Char attacker, Char defender, int damage ) {
		
		if (attacker instanceof Hero) {
			
			if (Random.Int( 6 ) == 0) {
				// Shadow strike - brief invisibility
				GLog.w( "The void blade cloaks you in shadows!" );
				attacker.sprite.emitter().burst( ShadowParticle.UP, 5 );
				
				// Grant brief invisibility after attack
				Buff.affect( attacker, Invisibility.class, 2f );
				
				defender.damage( Random.Int( 3, 8 ), this );
			}
		}
	}
	
	@Override
	public String desc() {
		return 
			"This blade seems to absorb light itself, its edges wreathed in shadow. " +
			"Forged from void-touched metal, it occasionally grants its wielder " +
			"brief concealment in darkness. The weapon whispers with otherworldly power.";
	}
}
