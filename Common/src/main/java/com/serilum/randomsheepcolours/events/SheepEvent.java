package com.serilum.randomsheepcolours.events;

import com.natamus.collective.data.GlobalVariables;
import com.serilum.randomsheepcolours.util.Reference;
import com.serilum.randomsheepcolours.util.Util;
import net.minecraft.network.chat.Component;
import net.minecraft.world.entity.AgeableMob;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.animal.Sheep;
import net.minecraft.world.item.DyeColor;
import net.minecraft.world.level.Level;

import java.util.Set;

public class SheepEvent {
	public static void onSheepSpawn(Level level, Entity entity) {
		if (level.isClientSide) {
			return;
		}
		
		if (!(entity instanceof Sheep)) {
			return;
		}
		
		String sheeptag = Reference.MOD_ID + ".coloured";
		Set<String> tags = entity.getTags();
		if (tags.contains(sheeptag)) {
			return;
		}
		
		if (Util.possibleColours == null) {
			return;
		}
		if (Util.possibleColours.size() < 1) {
			return;
		}
		
		Sheep sheep = (Sheep)entity;
		sheep.addTag(sheeptag);

		if (!sheep.getColor().equals(DyeColor.WHITE)) {
			return;
		}
		
		if (!((AgeableMob)entity).isBaby()) {
			int randomindex = GlobalVariables.random.nextInt(Util.possibleColours.size());
			final DyeColor randomcolour = Util.possibleColours.get(randomindex);
			
			if (!sheep.isAlive()) {
				return;
			}
			
			if (randomcolour == null) {
				sheep.setCustomName(Component.literal("jeb_"));
				sheep.setCustomNameVisible(false);
				sheep.addTag(Reference.MOD_ID + ".jeb");
			}
			else {
				sheep.setColor(randomcolour);
			}
		}
	}
}
