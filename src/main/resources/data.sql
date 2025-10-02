-- ============================================
-- SAMPLE DATA FOR USER-SPECIFIC LINK HUB
-- ============================================

-- First create users with email and password (password is hashed 'password123')
INSERT INTO users (username, email, password, display_name, bio, profile_image, created_at, updated_at, is_active) VALUES 
('john', 'john@example.com', 'ef92b778bafe771e89245b89ecbc08a44a4e166c06659911881f383d4473e94f', 'John Doe', 'Software Developer & Content Creator. Sharing my journey in tech and life!', 'https://example.com/avatars/john.jpg', CURRENT_TIMESTAMP, CURRENT_TIMESTAMP, true),
('trump', 'trump@example.com', 'ef92b778bafe771e89245b89ecbc08a44a4e166c06659911881f383d4473e94f', 'Donald Trump', 'Business mogul, former President. Make America Great Again!', 'https://example.com/avatars/trump.jpg', CURRENT_TIMESTAMP, CURRENT_TIMESTAMP, true),
('biden', 'biden@example.com', 'ef92b778bafe771e89245b89ecbc08a44a4e166c06659911881f383d4473e94f', 'Joe Biden', 'President of the United States. Building back better together.', 'https://example.com/avatars/biden.jpg', CURRENT_TIMESTAMP, CURRENT_TIMESTAMP, true);

-- John's Links (user_id = 1)
INSERT INTO links (title, url, description, platform, icon, display_order, color, is_featured, click_count, user_id, created_at, updated_at, is_active) VALUES 
-- John's Featured Social Media Links
('My Instagram', 'https://instagram.com/johndoe', 'Follow my coding journey and daily life', 'INSTAGRAM', 'fab fa-instagram', 0, '#E4405F', true, 156, 1, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP, true),
('GitHub Profile', 'https://github.com/johndoe', 'Check out my open source projects', 'GITHUB', 'fab fa-github', 1, '#181717', true, 234, 1, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP, true),
('LinkedIn', 'https://linkedin.com/in/johndoe', 'Professional networking and career updates', 'LINKEDIN', 'fab fa-linkedin', 2, '#0A66C2', true, 89, 1, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP, true),

-- John's Other Links
('YouTube Channel', 'https://youtube.com/@johndoe', 'Tech tutorials and coding vlogs', 'YOUTUBE', 'fab fa-youtube', 3, '#FF0000', false, 445, 1, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP, true),
('Twitter/X', 'https://twitter.com/johndoe', 'Tech thoughts and quick updates', 'TWITTER', 'fab fa-twitter', 4, '#1DA1F2', false, 178, 1, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP, true),
('Personal Website', 'https://johndoe.dev', 'Portfolio, blog, and contact info', 'WEBSITE', 'fas fa-globe', 5, '#6366F1', false, 267, 1, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP, true),
('Discord Server', 'https://discord.gg/johndoe', 'Join my tech community', 'DISCORD', 'fab fa-discord', 6, '#5865F2', false, 92, 1, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP, true),
('Twitch Stream', 'https://twitch.tv/johndoe', 'Live coding sessions', 'TWITCH', 'fab fa-twitch', 7, '#9146FF', false, 56, 1, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP, true);

-- Trump's Links (user_id = 2)
INSERT INTO links (title, url, description, platform, icon, display_order, color, is_featured, click_count, user_id, created_at, updated_at, is_active) VALUES 
-- Trump's Featured Links
('Truth Social', 'https://truthsocial.com/@realdonaldtrump', 'Official Truth Social profile', 'WEBSITE', 'fas fa-bullhorn', 0, '#FF6B35', true, 2450, 2, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP, true),
('Save America', 'https://saveamerica.com', 'Official Save America website', 'WEBSITE', 'fas fa-flag-usa', 1, '#C41E3A', true, 1876, 2, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP, true),
('Trump Store', 'https://shop.donaldjtrump.com', 'Official merchandise and books', 'WEBSITE', 'fas fa-store', 2, '#002868', true, 934, 2, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP, true),

-- Trump's Other Links
('Facebook', 'https://facebook.com/DonaldTrump', 'Facebook updates and news', 'FACEBOOK', 'fab fa-facebook', 3, '#1877F2', false, 3240, 2, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP, true),
('Instagram', 'https://instagram.com/realdonaldtrump', 'Photos and behind the scenes', 'INSTAGRAM', 'fab fa-instagram', 4, '#E4405F', false, 1560, 2, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP, true),
('Rumble', 'https://rumble.com/c/DonaldTrump', 'Video content and speeches', 'VIDEO', 'fas fa-video', 5, '#85C742', false, 667, 2, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP, true);

-- Biden's Links (user_id = 3)
INSERT INTO links (title, url, description, platform, icon, display_order, color, is_featured, click_count, user_id, created_at, updated_at, is_active) VALUES 
-- Biden's Featured Links
('White House', 'https://whitehouse.gov', 'Official White House website', 'WEBSITE', 'fas fa-landmark', 0, '#002D72', true, 5670, 3, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP, true),
('Twitter/X', 'https://twitter.com/JoeBiden', 'Official presidential updates', 'TWITTER', 'fab fa-twitter', 1, '#1DA1F2', true, 3450, 3, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP, true),
('Instagram', 'https://instagram.com/joebiden', 'Behind the scenes at the White House', 'INSTAGRAM', 'fab fa-instagram', 2, '#E4405F', true, 2100, 3, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP, true),

-- Biden's Other Links
('Facebook', 'https://facebook.com/JoeBiden', 'Connect with the administration', 'FACEBOOK', 'fab fa-facebook', 3, '#1877F2', false, 1890, 3, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP, true),
('YouTube', 'https://youtube.com/@WhiteHouse', 'Official speeches and events', 'YOUTUBE', 'fab fa-youtube', 4, '#FF0000', false, 4560, 3, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP, true),
('LinkedIn', 'https://linkedin.com/in/joebiden', 'Professional updates and policy', 'LINKEDIN', 'fab fa-linkedin', 5, '#0A66C2', false, 780, 3, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP, true),
('Contact', 'mailto:president@whitehouse.gov', 'Contact the President', 'EMAIL', 'fas fa-envelope', 6, '#EA4335', false, 234, 3, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP, true);
