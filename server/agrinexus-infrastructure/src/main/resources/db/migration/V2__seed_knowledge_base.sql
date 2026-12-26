-- Supported Crops
INSERT INTO crops (code, name, scientific_name, family, optimal_ph_min, optimal_ph_max, optimal_temp_min_c, optimal_temp_max_c, water_needs, description) VALUES
('TOMATO', 'Tomato', 'Solanum lycopersicum', 'Solanaceae', 6.0, 6.8, 18, 28, 'MODERATE', 'Warm-season fruiting crop sensitive to waterlogging, calcium imbalance, and fungal blights.'),
('WHEAT', 'Wheat', 'Triticum aestivum', 'Poaceae', 6.0, 7.0, 12, 24, 'MODERATE', 'Staple cereal crop susceptible to rusts, powdery mildew, and lodging under excess nitrogen.'),
('CORN', 'Corn (Maize)', 'Zea mays', 'Poaceae', 5.8, 7.0, 18, 30, 'HIGH', 'High-demand cereal crop with strong nitrogen requirement during vegetative growth.'),
('POTATO', 'Potato', 'Solanum tuberosum', 'Solanaceae', 5.0, 6.2, 15, 22, 'MODERATE', 'Cool-season tuber crop favoring slightly acidic, well-drained soil.'),
('RICE', 'Rice', 'Oryza sativa', 'Poaceae', 5.5, 6.5, 22, 34, 'VERY_HIGH', 'Semi-aquatic cereal crop requiring reliable water management and balanced potassium.'),
('SOYBEAN', 'Soybean', 'Glycine max', 'Fabaceae', 6.0, 6.8, 20, 30, 'MODERATE', 'Nitrogen-fixing legume sensitive to iron chlorosis in alkaline soils and root rot in wet clay.');

-- Observable Symptoms
INSERT INTO symptoms (code, name, part_affected, description) VALUES
('YELLOWING_LEAVES', 'Yellowing Leaves (Chlorosis)', 'Leaves', 'General yellowing of older or entire leaves.'),
('PALE_INTERVEINAL_YELLOWING', 'Interveinal Yellowing', 'Young Leaves', 'Yellow leaf tissue between green veins, typically on newer growth.'),
('STUNTED_GROWTH', 'Stunted Growth', 'Whole Plant', 'Noticeably reduced plant height, vigor, or leaf size.'),
('BROWN_LEAF_SPOTS', 'Brown Leaf Spots', 'Leaves', 'Circular or irregular brown lesions, sometimes with concentric rings.'),
('DARK_WATER_SOAKED_LESIONS', 'Dark Water-Soaked Lesions', 'Leaves/Stems', 'Dark green to black greasy-looking lesions that rapidly expand.'),
('WHITE_POWDERY_COATING', 'White Powdery Coating', 'Leaves', 'White flour-like fungal growth covering upper leaf surfaces.'),
('WILTING', 'Wilting', 'Leaves/Stems', 'Drooping foliage during daytime or persistently despite care.'),
('ROOT_ROT', 'Dark Mushy Roots', 'Roots', 'Brown or black soft roots with a sour or decayed odor.'),
('LEAF_CURL', 'Curling or Distorted Leaves', 'Leaves', 'Upward or downward curling, puckering, or twisting of young leaves.'),
('CHEWED_LEAVES', 'Chewed or Holes in Leaves', 'Leaves', 'Irregular notches, holes, or skeletonized foliage.'),
('STICKY_HONEYDEW', 'Sticky Residue (Honeydew)', 'Leaves/Stems', 'Glossy sticky coating on leaves often followed by sooty mold.'),
('RUST_PUSTULES', 'Orange/Red Rust Pustules', 'Leaves/Stems', 'Small powdery orange, reddish, or brown blisters on leaf surfaces.'),
('PURPLE_LEAVES', 'Purplish Discoloration', 'Leaves/Stems', 'Reddish-purple tinting on lower leaves or stems.'),
('SCORCHED_LEAF_EDGES', 'Scorched Leaf Margins', 'Leaves', 'Dry brown or burnt-looking tips and edges of leaves.'),
('WATERLOGGED_SOIL', 'Standing Water / Soggy Soil', 'Soil', 'Soil stays saturated with poor drainage or surface pooling.'),
('DRY_CRACKED_SOIL', 'Dry Cracked Soil', 'Soil', 'Hard, dry soil pulling away from stems with visible cracks.'),
('WEB_SPINNING', 'Fine Webbing on Foliage', 'Leaves', 'Delicate silk webbing on undersides of leaves or shoot tips.'),
('LODGING', 'Stem Lodging / Bending', 'Stems', 'Weak stems leaning or falling over near the soil surface.');

-- Predefined Agricultural Rules (14 rules across all 6 categories)
INSERT INTO agricultural_rules (code, title, category, severity, crop_code, summary, recommendation, preventive_measures, reference_source, active) VALUES
('NUT_NITROGEN_DEF', 'Possible Nitrogen Deficiency', 'NUTRIENT_DEFICIENCY', 'MODERATE', 'ALL',
 'Uniform yellowing of older leaves combined with slow or stunted growth commonly indicates insufficient available nitrogen.',
 'Apply a balanced nitrogen source such as composted manure, fish emulsion, or urea/ammonium nitrate according to soil test rates. Split applications during active vegetative growth.',
 'Conduct pre-season soil testing, incorporate organic matter, practice crop rotation with legumes, and avoid over-irrigation that leaches nitrate.',
 'FAO Plant Nutrition Guidelines', TRUE),

('NUT_PHOSPHORUS_DEF', 'Possible Phosphorus Deficiency', 'NUTRIENT_DEFICIENCY', 'MODERATE', 'ALL',
 'Purple-tinted leaves and weak, stunted growth frequently point to low phosphorus availability, especially in cold or acidic soils.',
 'Confirm with a soil test and apply rock phosphate, bone meal, or superphosphate banded near the root zone. Verify soil pH is near optimal so phosphorus remains soluble.',
 'Maintain soil pH between 6.0 and 7.0 where suitable for the crop and avoid planting warm-season crops into overly cold soils.',
 'University Extension Soil Fertility Guide', TRUE),

('NUT_IRON_CHLOROSIS', 'Possible Iron Chlorosis', 'NUTRIENT_DEFICIENCY', 'MODERATE', 'ALL',
 'Interveinal yellowing on young leaves paired with high soil pH strongly suggests iron lock-out rather than total absence in the soil.',
 'Apply chelated iron (Fe-EDDHA for alkaline soils) as a soil drench or foliar spray for rapid temporary relief. Gradually adjust pH with elemental sulfur if crop-appropriate.',
 'Select iron-efficient crop varieties, avoid over-liming, and maintain well-aerated soils with sufficient organic matter.',
 'USDA NRCS Micronutrient Reference', TRUE),

('SOIL_ACIDIC', 'Strongly Acidic Soil Condition', 'SOIL_CONDITION', 'MODERATE', 'ALL',
 'Low soil pH reduces availability of major nutrients (N, P, K, Ca, Mg) and can expose roots to aluminum toxicity.',
 'Perform a buffer pH test and incorporate agricultural lime (calcitic or dolomitic lime if magnesium is also low) several weeks before planting.',
 'Monitor soil pH annually, minimize excessive ammonium-based fertilizers, and add compost to buffer pH swings.',
 'FAO Soil Management Manual', TRUE),

('SOIL_ALKALINE', 'Strongly Alkaline Soil Condition', 'SOIL_CONDITION', 'MODERATE', 'ALL',
 'High soil pH restricts uptake of iron, zinc, manganese, and phosphorus.',
 'Incorporate elemental sulfur or acidifying organic amendments such as pine bark or compost based on soil texture and test recommendations.',
 'Use rainwater or low-bicarbonate irrigation water when feasible and test soil pH before applying lime or wood ash.',
 'USDA Soil Health Technical Note', TRUE),

('DIS_TOMATO_LATE_BLIGHT', 'Possible Late Blight (Tomato)', 'DISEASE', 'CRITICAL', 'TOMATO',
 'Dark water-soaked lesions under cool, humid conditions are characteristic of late blight (Phytophthora infestans).',
 'Remove and safely dispose of infected plant parts immediately (do not compost). Apply a registered copper-based or appropriate protective fungicide per local agricultural guidance.',
 'Use certified disease-free seedlings, maximize air circulation via pruning and spacing, avoid overhead irrigation, and rotate away from Solanaceae crops for 3 years.',
 'CIP / Extension Late Blight Advisory', TRUE),

('DIS_POTATO_LATE_BLIGHT', 'Possible Late Blight (Potato)', 'DISEASE', 'CRITICAL', 'POTATO',
 'Rapidly spreading dark water-soaked foliage lesions during cool, wet weather strongly resemble potato late blight.',
 'Isolate affected zones, halt overhead watering, and consult your local extension service for approved fungicide options to prevent tuber infection.',
 'Plant certified seed tubers, eliminate volunteer potato plants, hill tubers well, and monitor humidity forecasts closely.',
 'CIP Potato Disease Field Guide', TRUE),

('DIS_TOMATO_EARLY_BLIGHT', 'Possible Early Blight (Tomato)', 'DISEASE', 'HIGH', 'TOMATO',
 'Brown leaf spots with yellowing older foliage in warm humid conditions commonly indicate early blight (Alternaria solani).',
 'Prune lower affected leaves to halt upward splash spread, mulch the soil surface, and apply approved protective fungicides if pressure is high.',
 'Rotate crops every 2-3 years, stake plants for airflow, and water strictly at the base of the plant.',
 'University Extension Vegetable Pathology', TRUE),

('DIS_WHEAT_LEAF_RUST', 'Possible Leaf Rust (Wheat)', 'DISEASE', 'HIGH', 'WHEAT',
 'Orange-red rust pustules on wheat foliage during humid weather indicate probable leaf rust infection.',
 'Assess percentage of flag leaf affected and consult local agronomy guidance regarding triazole or strobilurin fungicide timing.',
 'Plant rust-resistant wheat cultivars, destroy volunteer wheat hosts between seasons, and follow balanced fertilization.',
 'CIMMYT Wheat Disease Guide', TRUE),

('DIS_POWDERY_MILDEW', 'Possible Powdery Mildew', 'DISEASE', 'MODERATE', 'ALL',
 'White powdery fungal coating on upper leaf surfaces under moderate humidity and warm days points to powdery mildew.',
 'Remove heavily infected leaves and consider sulfur, potassium bicarbonate, or horticultural oil sprays following label safety instructions.',
 'Improve canopy airflow, avoid crowding plants, and prevent excess nitrogen that produces overly tender foliage.',
 'Extension Plant Disease Compendium', TRUE),

('PEST_APHIDS', 'Possible Aphid Infestation', 'PEST', 'MODERATE', 'ALL',
 'Curling young leaves accompanied by sticky honeydew strongly indicate sap-sucking aphids.',
 'Spray affected stems with a strong stream of water or apply insecticidal soap / neem oil targeting leaf undersides. Encourage natural predators such as lady beetles.',
 'Inspect shoot tips weekly, remove weed hosts, and avoid broad-spectrum insecticides that kill beneficial predators.',
 'FAO Integrated Pest Management (IPM)', TRUE),

('PEST_SPIDER_MITES', 'Possible Spider Mite Infestation', 'PEST', 'HIGH', 'ALL',
 'Fine silk webbing, leaf yellowing, and hot dry conditions strongly point to spider mite feeding.',
 'Rinse foliage underside thoroughly, increase local humidity around plants, and apply horticultural oil or targeted miticide if infestation persists.',
 'Avoid drought stress, keep dust off foliage, and monitor leaf undersides with a hand lens during hot dry spells.',
 'IPM Spider Mite Management Sheet', TRUE),

('WATER_OVERWATERING_ROOT_ROT', 'Overwatering / Root Rot Risk', 'WATER_MANAGEMENT', 'HIGH', 'ALL',
 'Wilting combined with soggy, waterlogged soil or dark roots indicates oxygen starvation and probable root rot.',
 'Stop irrigation immediately, improve surface drainage, gently aerate compacted soil, and remove severely decayed roots or plants.',
 'Plant in well-draining soil or raised beds, check soil moisture 5-10 cm deep before watering, and avoid heavy clay without organic amendment.',
 'FAO Irrigation and Drainage Paper', TRUE),

('ENV_DROUGHT_HEAT_STRESS', 'Drought and Heat Stress', 'ENVIRONMENTAL', 'HIGH', 'ALL',
 'Wilting, scorched leaf margins, dry soil, and elevated temperatures indicate acute water deficit and heat stress.',
 'Provide deep, slow morning irrigation to rehydrate the root zone, apply organic mulch to conserve moisture, and use temporary shade cloth for sensitive crops.',
 'Maintain 5-8 cm of organic mulch, adopt drip irrigation, and schedule planting windows to avoid peak heat during flowering.',
 'FAO Climate-Smart Agriculture Sourcebook', TRUE);

-- Rule Conditions
-- NUT_NITROGEN_DEF
INSERT INTO rule_conditions (rule_id, field_name, operator, expected_value, expected_max_value, required, weight) VALUES
((SELECT id FROM agricultural_rules WHERE code = 'NUT_NITROGEN_DEF'), 'SYMPTOM', 'PRESENT', 'YELLOWING_LEAVES', NULL, TRUE, 40),
((SELECT id FROM agricultural_rules WHERE code = 'NUT_NITROGEN_DEF'), 'SYMPTOM', 'PRESENT', 'STUNTED_GROWTH', NULL, FALSE, 35),
((SELECT id FROM agricultural_rules WHERE code = 'NUT_NITROGEN_DEF'), 'SOIL_PH', 'LT', '6.0', NULL, FALSE, 15),
((SELECT id FROM agricultural_rules WHERE code = 'NUT_NITROGEN_DEF'), 'GROWTH_STAGE', 'EQ', 'VEGETATIVE', NULL, FALSE, 10);

-- NUT_PHOSPHORUS_DEF
INSERT INTO rule_conditions (rule_id, field_name, operator, expected_value, expected_max_value, required, weight) VALUES
((SELECT id FROM agricultural_rules WHERE code = 'NUT_PHOSPHORUS_DEF'), 'SYMPTOM', 'PRESENT', 'PURPLE_LEAVES', NULL, TRUE, 50),
((SELECT id FROM agricultural_rules WHERE code = 'NUT_PHOSPHORUS_DEF'), 'SYMPTOM', 'PRESENT', 'STUNTED_GROWTH', NULL, FALSE, 30),
((SELECT id FROM agricultural_rules WHERE code = 'NUT_PHOSPHORUS_DEF'), 'TEMPERATURE_C', 'LT', '16', NULL, FALSE, 20);

-- NUT_IRON_CHLOROSIS
INSERT INTO rule_conditions (rule_id, field_name, operator, expected_value, expected_max_value, required, weight) VALUES
((SELECT id FROM agricultural_rules WHERE code = 'NUT_IRON_CHLOROSIS'), 'SYMPTOM', 'PRESENT', 'PALE_INTERVEINAL_YELLOWING', NULL, TRUE, 55),
((SELECT id FROM agricultural_rules WHERE code = 'NUT_IRON_CHLOROSIS'), 'SOIL_PH', 'GT', '7.2', NULL, FALSE, 35),
((SELECT id FROM agricultural_rules WHERE code = 'NUT_IRON_CHLOROSIS'), 'SOIL_TEXTURE', 'EQ', 'CHALKY', NULL, FALSE, 10);

-- SOIL_ACIDIC
INSERT INTO rule_conditions (rule_id, field_name, operator, expected_value, expected_max_value, required, weight) VALUES
((SELECT id FROM agricultural_rules WHERE code = 'SOIL_ACIDIC'), 'SOIL_PH', 'LT', '5.5', NULL, TRUE, 70),
((SELECT id FROM agricultural_rules WHERE code = 'SOIL_ACIDIC'), 'SYMPTOM', 'PRESENT', 'STUNTED_GROWTH', NULL, FALSE, 15),
((SELECT id FROM agricultural_rules WHERE code = 'SOIL_ACIDIC'), 'SYMPTOM', 'PRESENT', 'YELLOWING_LEAVES', NULL, FALSE, 15);

-- SOIL_ALKALINE
INSERT INTO rule_conditions (rule_id, field_name, operator, expected_value, expected_max_value, required, weight) VALUES
((SELECT id FROM agricultural_rules WHERE code = 'SOIL_ALKALINE'), 'SOIL_PH', 'GT', '7.8', NULL, TRUE, 70),
((SELECT id FROM agricultural_rules WHERE code = 'SOIL_ALKALINE'), 'SYMPTOM', 'PRESENT', 'PALE_INTERVEINAL_YELLOWING', NULL, FALSE, 30);

-- DIS_TOMATO_LATE_BLIGHT
INSERT INTO rule_conditions (rule_id, field_name, operator, expected_value, expected_max_value, required, weight) VALUES
((SELECT id FROM agricultural_rules WHERE code = 'DIS_TOMATO_LATE_BLIGHT'), 'SYMPTOM', 'PRESENT', 'DARK_WATER_SOAKED_LESIONS', NULL, TRUE, 50),
((SELECT id FROM agricultural_rules WHERE code = 'DIS_TOMATO_LATE_BLIGHT'), 'HUMIDITY_PCT', 'GTE', '75', NULL, FALSE, 25),
((SELECT id FROM agricultural_rules WHERE code = 'DIS_TOMATO_LATE_BLIGHT'), 'TEMPERATURE_C', 'BETWEEN', '12', '24', FALSE, 25);

-- DIS_POTATO_LATE_BLIGHT
INSERT INTO rule_conditions (rule_id, field_name, operator, expected_value, expected_max_value, required, weight) VALUES
((SELECT id FROM agricultural_rules WHERE code = 'DIS_POTATO_LATE_BLIGHT'), 'SYMPTOM', 'PRESENT', 'DARK_WATER_SOAKED_LESIONS', NULL, TRUE, 50),
((SELECT id FROM agricultural_rules WHERE code = 'DIS_POTATO_LATE_BLIGHT'), 'HUMIDITY_PCT', 'GTE', '75', NULL, FALSE, 25),
((SELECT id FROM agricultural_rules WHERE code = 'DIS_POTATO_LATE_BLIGHT'), 'TEMPERATURE_C', 'BETWEEN', '10', '22', FALSE, 25);

-- DIS_TOMATO_EARLY_BLIGHT
INSERT INTO rule_conditions (rule_id, field_name, operator, expected_value, expected_max_value, required, weight) VALUES
((SELECT id FROM agricultural_rules WHERE code = 'DIS_TOMATO_EARLY_BLIGHT'), 'SYMPTOM', 'PRESENT', 'BROWN_LEAF_SPOTS', NULL, TRUE, 45),
((SELECT id FROM agricultural_rules WHERE code = 'DIS_TOMATO_EARLY_BLIGHT'), 'SYMPTOM', 'PRESENT', 'YELLOWING_LEAVES', NULL, FALSE, 25),
((SELECT id FROM agricultural_rules WHERE code = 'DIS_TOMATO_EARLY_BLIGHT'), 'HUMIDITY_PCT', 'GTE', '65', NULL, FALSE, 15),
((SELECT id FROM agricultural_rules WHERE code = 'DIS_TOMATO_EARLY_BLIGHT'), 'TEMPERATURE_C', 'BETWEEN', '20', '30', FALSE, 15);

-- DIS_WHEAT_LEAF_RUST
INSERT INTO rule_conditions (rule_id, field_name, operator, expected_value, expected_max_value, required, weight) VALUES
((SELECT id FROM agricultural_rules WHERE code = 'DIS_WHEAT_LEAF_RUST'), 'SYMPTOM', 'PRESENT', 'RUST_PUSTULES', NULL, TRUE, 60),
((SELECT id FROM agricultural_rules WHERE code = 'DIS_WHEAT_LEAF_RUST'), 'HUMIDITY_PCT', 'GTE', '65', NULL, FALSE, 20),
((SELECT id FROM agricultural_rules WHERE code = 'DIS_WHEAT_LEAF_RUST'), 'TEMPERATURE_C', 'BETWEEN', '15', '25', FALSE, 20);

-- DIS_POWDERY_MILDEW
INSERT INTO rule_conditions (rule_id, field_name, operator, expected_value, expected_max_value, required, weight) VALUES
((SELECT id FROM agricultural_rules WHERE code = 'DIS_POWDERY_MILDEW'), 'SYMPTOM', 'PRESENT', 'WHITE_POWDERY_COATING', NULL, TRUE, 65),
((SELECT id FROM agricultural_rules WHERE code = 'DIS_POWDERY_MILDEW'), 'HUMIDITY_PCT', 'BETWEEN', '50', '80', FALSE, 20),
((SELECT id FROM agricultural_rules WHERE code = 'DIS_POWDERY_MILDEW'), 'TEMPERATURE_C', 'BETWEEN', '18', '28', FALSE, 15);

-- PEST_APHIDS
INSERT INTO rule_conditions (rule_id, field_name, operator, expected_value, expected_max_value, required, weight) VALUES
((SELECT id FROM agricultural_rules WHERE code = 'PEST_APHIDS'), 'SYMPTOM', 'PRESENT', 'STICKY_HONEYDEW', NULL, FALSE, 45),
((SELECT id FROM agricultural_rules WHERE code = 'PEST_APHIDS'), 'SYMPTOM', 'PRESENT', 'LEAF_CURL', NULL, FALSE, 35),
((SELECT id FROM agricultural_rules WHERE code = 'PEST_APHIDS'), 'SYMPTOM', 'PRESENT', 'STUNTED_GROWTH', NULL, FALSE, 20);

-- PEST_SPIDER_MITES
INSERT INTO rule_conditions (rule_id, field_name, operator, expected_value, expected_max_value, required, weight) VALUES
((SELECT id FROM agricultural_rules WHERE code = 'PEST_SPIDER_MITES'), 'SYMPTOM', 'PRESENT', 'WEB_SPINNING', NULL, TRUE, 50),
((SELECT id FROM agricultural_rules WHERE code = 'PEST_SPIDER_MITES'), 'SYMPTOM', 'PRESENT', 'YELLOWING_LEAVES', NULL, FALSE, 20),
((SELECT id FROM agricultural_rules WHERE code = 'PEST_SPIDER_MITES'), 'TEMPERATURE_C', 'GTE', '26', NULL, FALSE, 15),
((SELECT id FROM agricultural_rules WHERE code = 'PEST_SPIDER_MITES'), 'HUMIDITY_PCT', 'LTE', '45', NULL, FALSE, 15);

-- WATER_OVERWATERING_ROOT_ROT
INSERT INTO rule_conditions (rule_id, field_name, operator, expected_value, expected_max_value, required, weight) VALUES
((SELECT id FROM agricultural_rules WHERE code = 'WATER_OVERWATERING_ROOT_ROT'), 'SYMPTOM', 'PRESENT', 'ROOT_ROT', NULL, FALSE, 35),
((SELECT id FROM agricultural_rules WHERE code = 'WATER_OVERWATERING_ROOT_ROT'), 'SYMPTOM', 'PRESENT', 'WATERLOGGED_SOIL', NULL, FALSE, 30),
((SELECT id FROM agricultural_rules WHERE code = 'WATER_OVERWATERING_ROOT_ROT'), 'SOIL_MOISTURE_PCT', 'GT', '80', NULL, FALSE, 25),
((SELECT id FROM agricultural_rules WHERE code = 'WATER_OVERWATERING_ROOT_ROT'), 'SYMPTOM', 'PRESENT', 'WILTING', NULL, FALSE, 10);

-- ENV_DROUGHT_HEAT_STRESS
INSERT INTO rule_conditions (rule_id, field_name, operator, expected_value, expected_max_value, required, weight) VALUES
((SELECT id FROM agricultural_rules WHERE code = 'ENV_DROUGHT_HEAT_STRESS'), 'SYMPTOM', 'PRESENT', 'WILTING', NULL, FALSE, 25),
((SELECT id FROM agricultural_rules WHERE code = 'ENV_DROUGHT_HEAT_STRESS'), 'SYMPTOM', 'PRESENT', 'SCORCHED_LEAF_EDGES', NULL, FALSE, 25),
((SELECT id FROM agricultural_rules WHERE code = 'ENV_DROUGHT_HEAT_STRESS'), 'SYMPTOM', 'PRESENT', 'DRY_CRACKED_SOIL', NULL, FALSE, 20),
((SELECT id FROM agricultural_rules WHERE code = 'ENV_DROUGHT_HEAT_STRESS'), 'SOIL_MOISTURE_PCT', 'LT', '25', NULL, FALSE, 15),
((SELECT id FROM agricultural_rules WHERE code = 'ENV_DROUGHT_HEAT_STRESS'), 'TEMPERATURE_C', 'GT', '32', NULL, FALSE, 15);
