package net.davrial.ancindicators.configuration;

import net.neoforged.neoforge.common.ModConfigSpec;

public class AdditionalColorsConfigConfiguration {
	public static final ModConfigSpec.Builder BUILDER = new ModConfigSpec.Builder();
	public static final ModConfigSpec SPEC;
	public static final ModConfigSpec.ConfigValue<String> ADDITIONALMODDEDCOLORSVARIABLE;
	static {
		ADDITIONALMODDEDCOLORSVARIABLE = BUILDER.comment(
				"This config exists for mods that add additional colors, to be able to detect them for recoloring. Format as such, without the quotation marks: ''color1|color2|color3''. If you dont format like this then none of the added colors will work.")
				.define("Additional Modded Colors", "examplecolor1|examplecolor2|examplecolor3");

		SPEC = BUILDER.build();
	}

}
