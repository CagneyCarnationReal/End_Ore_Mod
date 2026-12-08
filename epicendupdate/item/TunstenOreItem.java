package net.mcreator.epicendupdate.item;

import net.minecraft.world.item.Rarity;
import net.minecraft.world.item.Item;

public class TunstenOreItem extends Item {
	public TunstenOreItem(Item.Properties properties) {
		super(properties.rarity(Rarity.EPIC).stacksTo(65));
	}
}