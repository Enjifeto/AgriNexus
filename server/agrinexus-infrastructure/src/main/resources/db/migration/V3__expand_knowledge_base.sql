-- Expanded AgriNexus Knowledge Base (V3)
-- Adds additional crops, symptoms, and agricultural rules for a richer first draft.

INSERT INTO crops (code, name, scientific_name, family, optimal_ph_min, optimal_ph_max, optimal_temp_min_c, optimal_temp_max_c, water_needs, description) VALUES
('ONION', 'Onion', 'Allium cepa', 'Amaryllidaceae', 6.0, 7.0, 13, 24, 'MODERATE', 'Cool-season bulb crop sensitive to purple blotch, thrips, and poor drainage.'),
('CARROT', 'Carrot', 'Daucus carota', 'Apiaceae', 6.0, 6.8, 16, 21, 'MODERATE', 'Root crop requiring loose, stone-free, well-drained soil to avoid forking and rot.');

INSERT INTO symptoms (code, name, part_affected, description) VALUES
('SILVER_STREAKS', 'Silvery Streaks / Stippling', 'Leaves', 'Silvery-white streaks or scraped patches caused by piercing-sucking pests.'),
('LEAF_MINES', 'Winding Leaf Tunnels', 'Leaves', 'Pale serpentine trails or blotches inside leaf tissue.'),
('NECK_SOFT_ROT', 'Soft Rot at Bulb/Stem Base', 'Base/Bulb', 'Water-soaked mushy tissue near the soil line with foul smell.'),
('FRUIT_BLOSSOM_END_ROT', 'Dark Sunken Fruit Base', 'Fruit', 'Leathery dark brown or black patch at the blossom end of developing fruit.');

INSERT INTO agricultural_rules (code, title, category, severity, crop_code, summary, recommendation, preventive_measures, reference_source, active) VALUES
('NUT_CALCIUM_BER', 'Possible Calcium Deficiency (Blossom-End Rot)', 'NUTRIENT_DEFICIENCY', 'MODERATE', 'TOMATO',
 'Dark sunken patches on the blossom end of fruits commonly result from irregular watering limiting calcium transport.',
 'Maintain even soil moisture with consistent irrigation, avoid high-nitrogen fertilizers during fruiting, and apply calcium nitrate only if soil test indicates deficiency.',
 'Mulch soil to stabilize moisture, keep soil pH between 6.2 and 6.8, and avoid root damage during cultivation.',
 'University Extension Vegetable Nutrition Guide', TRUE),

('NUT_POTASSIUM_DEF', 'Possible Potassium Deficiency', 'NUTRIENT_DEFICIENCY', 'MODERATE', 'ALL',
 'Scorched or yellowed margins on older leaves with weak stems often indicate insufficient potassium.',
 'Apply muriate or sulfate of potash based on soil test recommendations and avoid excessive nitrogen or magnesium applications.',
 'Incorporate composted organic matter and maintain balanced N-P-K fertilization throughout the season.',
 'FAO Plant Nutrition Guidelines', TRUE),

('PEST_THRIPS', 'Possible Thrips Infestation', 'PEST', 'MODERATE', 'ALL',
 'Silvery streaks and distorted young leaves during warm weather suggest thrips feeding.',
 'Monitor with blue or yellow sticky traps, rinse foliage with water, and use insecticidal soap, neem oil, or beneficial predatory mites if populations exceed threshold.',
 'Remove weed hosts around field margins and inspect transplants before setting out.',
 'FAO IPM Field Guide', TRUE),

('PEST_LEAF_MINER', 'Possible Leaf Miner Activity', 'PEST', 'LOW', 'ALL',
 'Pale winding tunnels inside leaves are characteristic of leaf miner larvae.',
 'Prune and destroy heavily mined leaves, conserve parasitic wasps, and avoid unnecessary broad-spectrum insecticides.',
 'Use floating row covers on young seedlings and clear crop residues promptly after harvest.',
 'Extension Integrated Pest Management', TRUE),

('PEST_CHEWING_INSECTS', 'Possible Chewing Pest Damage', 'PEST', 'MODERATE', 'ALL',
 'Irregular holes or chewed leaf margins indicate caterpillars, beetles, or grasshoppers.',
 'Inspect undersides of leaves at dusk/dawn to identify the pest; hand-pick small infestations or use targeted biological controls such as Bacillus thuringiensis (Bt) for caterpillars.',
 'Rotate crops, encourage insectivorous birds, and maintain field sanitation.',
 'FAO IPM Field Guide', TRUE),

('DIS_CORN_LODGING_STALK_ROT', 'Possible Corn Stalk Rot / Lodging Risk', 'DISEASE', 'HIGH', 'CORN',
 'Weak bending stems combined with water stress or high humidity late in the season indicate elevated stalk rot risk.',
 'Prioritize early harvest of affected fields to limit yield loss, avoid mechanical stem injury, and verify potassium balance for next season.',
 'Choose stalk-rot-resistant hybrids, avoid excessive plant density, and manage foliar diseases to protect stalk strength.',
 'University Extension Field Crop Guide', TRUE),

('DIS_ONION_NECK_ROT', 'Possible Bacterial or Fungal Neck Rot', 'DISEASE', 'HIGH', 'ONION',
 'Soft water-soaked decay at the bulb neck during wet or high-humidity conditions points to neck or basal rot.',
 'Remove infected bulbs immediately, cease irrigation prior to maturity, and cure harvested bulbs thoroughly in dry, ventilated conditions.',
 'Rotate away from alliums for 3-4 years, ensure well-drained beds, and avoid bruising bulbs during harvest.',
 'Allium Disease Management Guide', TRUE);

-- Rule Conditions for V3 rules
INSERT INTO rule_conditions (rule_id, field_name, operator, expected_value, expected_max_value, required, weight) VALUES
((SELECT id FROM agricultural_rules WHERE code = 'NUT_CALCIUM_BER'), 'SYMPTOM', 'PRESENT', 'FRUIT_BLOSSOM_END_ROT', NULL, TRUE, 60),
((SELECT id FROM agricultural_rules WHERE code = 'NUT_CALCIUM_BER'), 'GROWTH_STAGE', 'EQ', 'FRUITING', NULL, FALSE, 20),
((SELECT id FROM agricultural_rules WHERE code = 'NUT_CALCIUM_BER'), 'SOIL_PH', 'LT', '6.0', NULL, FALSE, 20);

INSERT INTO rule_conditions (rule_id, field_name, operator, expected_value, expected_max_value, required, weight) VALUES
((SELECT id FROM agricultural_rules WHERE code = 'NUT_POTASSIUM_DEF'), 'SYMPTOM', 'PRESENT', 'SCORCHED_LEAF_EDGES', NULL, TRUE, 55),
((SELECT id FROM agricultural_rules WHERE code = 'NUT_POTASSIUM_DEF'), 'SYMPTOM', 'PRESENT', 'YELLOWING_LEAVES', NULL, FALSE, 25),
((SELECT id FROM agricultural_rules WHERE code = 'NUT_POTASSIUM_DEF'), 'SYMPTOM', 'PRESENT', 'LODGING', NULL, FALSE, 20);

INSERT INTO rule_conditions (rule_id, field_name, operator, expected_value, expected_max_value, required, weight) VALUES
((SELECT id FROM agricultural_rules WHERE code = 'PEST_THRIPS'), 'SYMPTOM', 'PRESENT', 'SILVER_STREAKS', NULL, TRUE, 60),
((SELECT id FROM agricultural_rules WHERE code = 'PEST_THRIPS'), 'SYMPTOM', 'PRESENT', 'LEAF_CURL', NULL, FALSE, 20),
((SELECT id FROM agricultural_rules WHERE code = 'PEST_THRIPS'), 'TEMPERATURE_C', 'GTE', '22', NULL, FALSE, 20);

INSERT INTO rule_conditions (rule_id, field_name, operator, expected_value, expected_max_value, required, weight) VALUES
((SELECT id FROM agricultural_rules WHERE code = 'PEST_LEAF_MINER'), 'SYMPTOM', 'PRESENT', 'LEAF_MINES', NULL, TRUE, 80),
((SELECT id FROM agricultural_rules WHERE code = 'PEST_LEAF_MINER'), 'SYMPTOM', 'PRESENT', 'STUNTED_GROWTH', NULL, FALSE, 20);

INSERT INTO rule_conditions (rule_id, field_name, operator, expected_value, expected_max_value, required, weight) VALUES
((SELECT id FROM agricultural_rules WHERE code = 'PEST_CHEWING_INSECTS'), 'SYMPTOM', 'PRESENT', 'CHEWED_LEAVES', NULL, TRUE, 80),
((SELECT id FROM agricultural_rules WHERE code = 'PEST_CHEWING_INSECTS'), 'SYMPTOM', 'PRESENT', 'STUNTED_GROWTH', NULL, FALSE, 20);

INSERT INTO rule_conditions (rule_id, field_name, operator, expected_value, expected_max_value, required, weight) VALUES
((SELECT id FROM agricultural_rules WHERE code = 'DIS_CORN_LODGING_STALK_ROT'), 'SYMPTOM', 'PRESENT', 'LODGING', NULL, TRUE, 55),
((SELECT id FROM agricultural_rules WHERE code = 'DIS_CORN_LODGING_STALK_ROT'), 'HUMIDITY_PCT', 'GTE', '70', NULL, FALSE, 25),
((SELECT id FROM agricultural_rules WHERE code = 'DIS_CORN_LODGING_STALK_ROT'), 'GROWTH_STAGE', 'EQ', 'MATURATION', NULL, FALSE, 20);

INSERT INTO rule_conditions (rule_id, field_name, operator, expected_value, expected_max_value, required, weight) VALUES
((SELECT id FROM agricultural_rules WHERE code = 'DIS_ONION_NECK_ROT'), 'SYMPTOM', 'PRESENT', 'NECK_SOFT_ROT', NULL, TRUE, 60),
((SELECT id FROM agricultural_rules WHERE code = 'DIS_ONION_NECK_ROT'), 'HUMIDITY_PCT', 'GTE', '70', NULL, FALSE, 20),
((SELECT id FROM agricultural_rules WHERE code = 'DIS_ONION_NECK_ROT'), 'SYMPTOM', 'PRESENT', 'WATERLOGGED_SOIL', NULL, FALSE, 20);
