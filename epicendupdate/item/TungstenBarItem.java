package net.mcreator.epicendupdate.item;

import net.minecraft.world.item.Rarity;
import net.minecraft.world.item.Item;

public class TungstenBarItem extends Item {
	public TungstenBarItem(Item.Properties properties) {
		super(properties.rarity(Rarity.EPIC).fireResistant());
	}
}