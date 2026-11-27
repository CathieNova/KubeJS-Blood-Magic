# KubeJS Blood Magic

Adds Blood Magic recipe support to KubeJS for Minecraft 1.20.1.

[Report issues on GitHub](https://github.com/CathieNova/KubeJS-Blood-Magic/issues)

## Supported recipe types

### Blood Altar

```js
event.recipes.bloodmagic.altar(output, input)
    .upgradeLevel(int)
    .altarSyphon(int)
    .consumptionRate(int)
    .drainRate(int)
```

| Option | Default | Description |
| --- | --- | --- |
| `upgradeLevel` | `0` | Minimum altar tier, where `0` is tier 1. |
| `altarSyphon` | `1000` | Total LP required. |
| `consumptionRate` | `5` | LP consumed per tick while crafting. |
| `drainRate` | `5` | Progress lost per tick when the altar runs out of LP. |

### Arcane Ashes

```js
event.recipes.bloodmagic.array(output, baseInput, addedInput)
    .texture(string)
```

`texture` is the path of the array texture and defaults to `bloodmagic:textures/models/alchemyarrays/sunarray.png`.

### Hellfire Forge

```js
event.recipes.bloodmagic.soulforge(output, input)
event.recipes.bloodmagic.soulforge(output, input0, input1, input2, input3)
    .minimumDrain(float)
    .drain(float)
```

One to four inputs are accepted.

| Option | Default | Description |
| --- | --- | --- |
| `minimumDrain` | `1.0` | Will required in the gem before crafting can start. |
| `drain` | `2.5` | Will consumed by the craft. |

### Alchemical Reaction Chamber

```js
event.recipes.bloodmagic.arc(output, input, tool)
    .consumeingredient(boolean)
    .inputsize(int)
    .inputFluid({ fluid: 'minecraft:water', amount: 1000 })
    .outputFluid({ fluid: 'minecraft:lava', amount: 50 })
    .addedoutput([{ type: 'minecraft:flint', chance: 0.25 }])
```

| Option | Default | Description |
| --- | --- | --- |
| `consumeingredient` | `true` | When `false`, an input with a container item (such as a filled bucket) leaves that container behind. |
| `inputsize` | `1` | Number of input items used per craft. |
| `inputFluid` | none | Fluid required by the recipe. Use `fluid` or `tag`, plus `amount`. Accepts one entry or an array of alternatives. |
| `outputFluid` | none | Fluid produced by the recipe. A single entry with `fluid` and `amount`. |
| `addedoutput` | none | Array of up to three extra outputs. Each takes `type`, `chance` and an optional `mainchance` (default `0.0`). |

Fluid entries also accept an optional `nbt` string.

```js
.inputFluid({ tag: 'forge:water', amount: 1000 })
.inputFluid([{ fluid: 'minecraft:water', amount: 1000 }, { fluid: 'minecraft:lava', amount: 250 }])
```

### Alchemy Table

```js
event.recipes.bloodmagic.alchemytable(output, [input])
    .syphon(int)
    .ticks(int)
    .upgradeLevel(int)
```

Up to six input items are accepted. A count such as `'2x minecraft:stick'` fills two of those slots.

| Option | Default | Description |
| --- | --- | --- |
| `syphon` | `1000` | Total LP required. |
| `ticks` | `100` | Crafting time in ticks. |
| `upgradeLevel` | `0` | Minimum Blood Orb tier. |

## Example

`kubejs/server_scripts/bloodmagic.js`

```js
ServerEvents.recipes(event => {
    event.recipes.bloodmagic.altar('minecraft:apple', 'minecraft:dirt')
    event.recipes.bloodmagic.altar('minecraft:iron_ingot', 'minecraft:coal')
        .upgradeLevel(0)
        .altarSyphon(2500)

    event.recipes.bloodmagic.alchemytable('minecraft:apple', ['minecraft:stick', 'minecraft:dirt'])
    event.recipes.bloodmagic.alchemytable('minecraft:stick', ['minecraft:oak_planks'])
        .syphon(250)
        .ticks(200)

    event.recipes.bloodmagic.array('minecraft:apple', 'minecraft:oak_sapling', 'minecraft:dirt')

    event.recipes.bloodmagic.arc('bloodmagic:sulfur', '#forge:netherrack', '#bloodmagic:arc/explosive')
        .consumeingredient(false)
        .outputFluid({ fluid: 'minecraft:lava', amount: 50 })

    event.recipes.bloodmagic.arc('minecraft:clay', 'minecraft:sand', '#bloodmagic:arc/resonator')
        .inputFluid({ tag: 'forge:water', amount: 1000 })
        .addedoutput([{ type: 'minecraft:flint', chance: 0.25 }])

    event.recipes.bloodmagic.soulforge('minecraft:apple', 'minecraft:oak_sapling', 'minecraft:stick', 'minecraft:dirt')
        .minimumDrain(400.0)
        .drain(3.5)
})
```
