const { SlashCommandBuilder } = require('discord.js');

module.exports = {
	data: new SlashCommandBuilder().setName('send_release').setDescription('Sends the latest release to a channel.'),
	async execute(interaction) {
		await interaction.reply("asd");
	},
};