-- ============================================
-- SAMPLE DATA FOR PERSONAL LINK HUB
-- ============================================

INSERT INTO links (title, url, description, platform, icon, display_order, color, is_featured, click_count, created_at, updated_at, is_active) VALUES 
-- Featured Social Media Links
('My Facebook', 'https://facebook.com/johndoe', 'Follow me on Facebook for updates', 'FACEBOOK', 'fab fa-facebook', 0, '#1877F2', true, 45, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP, true),
('Instagram Profile', 'https://instagram.com/johndoe', 'Check out my photos and stories', 'INSTAGRAM', 'fab fa-instagram', 1, '#E4405F', true, 78, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP, true),
('Twitter/X Handle', 'https://twitter.com/johndoe', 'Follow my thoughts and updates', 'TWITTER', 'fab fa-twitter', 2, '#1DA1F2', true, 32, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP, true),

-- Professional Links
('LinkedIn Profile', 'https://linkedin.com/in/johndoe', 'Connect with me professionally', 'LINKEDIN', 'fab fa-linkedin', 3, '#0A66C2', false, 23, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP, true),
('GitHub Projects', 'https://github.com/johndoe', 'Check out my code and projects', 'GITHUB', 'fab fa-github', 4, '#181717', false, 56, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP, true),

-- Creative and Media Links
('YouTube Channel', 'https://youtube.com/@johndoe', 'Subscribe to my channel', 'YOUTUBE', 'fab fa-youtube', 5, '#FF0000', false, 89, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP, true),
('TikTok Videos', 'https://tiktok.com/@johndoe', 'Fun short videos and content', 'TIKTOK', 'fab fa-tiktok', 6, '#000000', false, 67, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP, true),
('Spotify Playlist', 'https://open.spotify.com/user/johndoe', 'Listen to my curated playlists', 'SPOTIFY', 'fab fa-spotify', 7, '#1DB954', false, 12, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP, true),

-- Personal and Business
('Personal Website', 'https://johndoe.com', 'My personal portfolio and blog', 'WEBSITE', 'fas fa-globe', 8, '#6366F1', false, 34, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP, true),
('Email Contact', 'mailto:john@johndoe.com', 'Get in touch via email', 'EMAIL', 'fas fa-envelope', 9, '#EA4335', false, 15, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP, true),

-- Additional Social Platforms
('Discord Server', 'https://discord.gg/johndoe', 'Join my community server', 'DISCORD', 'fab fa-discord', 10, '#5865F2', false, 28, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP, true),
('Twitch Stream', 'https://twitch.tv/johndoe', 'Watch me live stream gaming', 'TWITCH', 'fab fa-twitch', 11, '#9146FF', false, 19, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP, true);
