-- ==========================================================
-- INSERTION DES UTILISATEURS (Mot de passe: password123)
-- ==========================================================

-- ==========================================================
-- DOCUMENTS POUR JEAN (User ID: 52)
-- Note: 'data' reçoit un binaire vide via decode('', 'hex')
-- ==========================================================
INSERT INTO document (name, visiblity, password, created_at, user_id, data) VALUES
                                                                                ('Note de projet', 0, NULL, CURRENT_TIMESTAMP, 52, decode('', 'hex')),
                                                                                ('Code source API', 2, NULL, CURRENT_TIMESTAMP, 52, decode('', 'hex')),
                                                                                ('Planning Semaine', 0, NULL, CURRENT_TIMESTAMP, 52, decode('', 'hex')),
                                                                                ('Acces Serveur', 1, 'key123', CURRENT_TIMESTAMP, 52, decode('', 'hex')),
                                                                                ('Idées Startup', 2, NULL, CURRENT_TIMESTAMP, 52, decode('', 'hex')),
                                                                                ('Contact Client', 1, 'client45', CURRENT_TIMESTAMP, 52, decode('', 'hex')),
                                                                                ('Facture Janvier', 2, NULL, CURRENT_TIMESTAMP, 52, decode('', 'hex')),
                                                                                ('Tuto Spring Boot', 0, NULL, CURRENT_TIMESTAMP, 52, decode('', 'hex')),
                                                                                ('Logs Erreurs', 0, NULL, CURRENT_TIMESTAMP, 52, decode('', 'hex')),
                                                                                ('Draft Email', 2, NULL, CURRENT_TIMESTAMP, 52, decode('', 'hex'));

-- ==========================================================
-- DOCUMENTS POUR MARIE (User ID: 2)
-- ==========================================================
INSERT INTO document (name, visiblity, password, created_at, user_id, data) VALUES
                                                                                ('Recherche Atome', 0, NULL, CURRENT_TIMESTAMP, 2, decode('', 'hex')),
                                                                                ('Journal intime', 2, NULL, CURRENT_TIMESTAMP, 2, decode('', 'hex')),
                                                                                ('Protocole Labo', 1, 'labo99', CURRENT_TIMESTAMP, 2, decode('', 'hex')),
                                                                                ('Budget Labo', 1, 'money', CURRENT_TIMESTAMP, 2, decode('', 'hex')),
                                                                                ('Liste Courses', 0, NULL, CURRENT_TIMESTAMP, 2, decode('', 'hex')),
                                                                                ('Conférence Paris', 0, NULL, CURRENT_TIMESTAMP, 2, decode('', 'hex')),
                                                                                ('Secret Défense', 2, NULL, CURRENT_TIMESTAMP, 2, decode('', 'hex')),
                                                                                ('Mots de passe', 1, 'safe_marie', CURRENT_TIMESTAMP, 2, decode('', 'hex')),
                                                                                ('Photo Famille', 2, NULL, CURRENT_TIMESTAMP, 2, decode('', 'hex')),
                                                                                ('Recette Gâteau', 0, NULL, CURRENT_TIMESTAMP, 2, decode('', 'hex'));