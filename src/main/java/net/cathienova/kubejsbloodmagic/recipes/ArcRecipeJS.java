package net.cathienova.kubejsbloodmagic.recipes;

import dev.latvian.mods.kubejs.item.InputItem;
import dev.latvian.mods.kubejs.item.OutputItem;
import dev.latvian.mods.kubejs.recipe.RecipeKey;
import dev.latvian.mods.kubejs.recipe.component.*;
import dev.latvian.mods.kubejs.recipe.schema.RecipeSchema;
import net.cathienova.kubejsbloodmagic.components.AddedOutputComponent;

public interface ArcRecipeJS
{
	RecipeKey<InputItem> input = ItemComponents.INPUT.key("input").noBuilders();
	RecipeKey<OutputItem> output = ItemComponents.OUTPUT.key("output").noBuilders();
	RecipeKey<Integer> inputsize = NumberComponent.INT.key("inputsize")
			.optional(1).alwaysWrite();
	RecipeKey<Boolean> consumeingredient = BooleanComponent.BOOLEAN.key("consumeingredient")
			.optional(true).alwaysWrite();

	RecipeKey<InputItem> tool = ItemComponents.INPUT.key("tool");
	RecipeComponentBuilder addedoutput = new AddedOutputComponent();

	RecipeKey<RecipeComponentBuilderMap[]> addedOutputs = addedoutput.asArray().key("addedoutput")
			.optional(new RecipeComponentBuilderMap[] {});

	RecipeComponentBuilder outputFluid = RecipeComponent.builder()
			.add(StringComponent.ID.key("fluid"))
			.add(NumberComponent.INT.key("amount"))
			.add(StringComponent.ANY.key("nbt").defaultOptional());

	RecipeKey<RecipeComponentBuilderMap> outputFluids = outputFluid.key("outputFluid")
			.defaultOptional();

	RecipeComponentBuilder inputFluid = RecipeComponent.builder()
			.add(StringComponent.ID.key("fluid").defaultOptional())
			.add(StringComponent.ID.key("tag").defaultOptional())
			.add(NumberComponent.INT.key("amount"))
			.add(StringComponent.ANY.key("nbt").defaultOptional());

	RecipeKey<RecipeComponentBuilderMap[]> inputFluids = inputFluid.asArrayOrSelf().key("inputFluid")
			.optional(new RecipeComponentBuilderMap[] {});

	RecipeSchema SCHEMA = new RecipeSchema(output, input, tool, inputFluids, addedOutputs, consumeingredient, inputsize, outputFluids);
}
