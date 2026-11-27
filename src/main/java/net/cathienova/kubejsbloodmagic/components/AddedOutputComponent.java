package net.cathienova.kubejsbloodmagic.components;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import dev.latvian.mods.kubejs.recipe.RecipeJS;
import dev.latvian.mods.kubejs.recipe.component.ItemComponents;
import dev.latvian.mods.kubejs.recipe.component.NumberComponent;
import dev.latvian.mods.kubejs.recipe.component.RecipeComponentBuilder;
import dev.latvian.mods.kubejs.recipe.component.RecipeComponentBuilderMap;

public class AddedOutputComponent extends RecipeComponentBuilder
{
	public AddedOutputComponent()
	{
		super(3);
		add(ItemComponents.OUTPUT.key("type"));
		add(NumberComponent.FLOAT.key("chance"));
		add(NumberComponent.FLOAT.key("mainchance").optional(0F));
	}

	@Override
	public JsonElement write(RecipeJS recipe, RecipeComponentBuilderMap value)
	{
		JsonObject json = super.write(recipe, value).getAsJsonObject();

		// Blood Magic requires mainchance, but builders leave out unset optional keys
		if (!json.has("mainchance"))
		{
			json.addProperty("mainchance", 0F);
		}

		return json;
	}
}
