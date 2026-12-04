package cc.cassian.paintings;

import folk.sisby.kaleido.api.WrappedConfig;
import folk.sisby.kaleido.lib.quiltconfig.api.annotations.Comment;

public class ModConfig extends WrappedConfig {
	@Comment("Instead of dropping randomized paintings, paintings will always drop the same painting.")
	public boolean paintingsDropWithVariant = true;
	@Comment("Adds dynamically generated recipes for converting Paintings in the stonecutter.")
	public boolean stonecutterRecipes = true;
}
