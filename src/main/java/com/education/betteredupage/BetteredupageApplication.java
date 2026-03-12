package com.education.betteredupage;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;

@SpringBootApplication
public class BetteredupageApplication
{
	public static void main(String[] args)
	{
		loadDotEnv();
		SpringApplication.run(BetteredupageApplication.class, args);
	}

	private static void loadDotEnv()
	{
		Path path = Paths.get(".env");
		if (!Files.exists(path))
		{
			return;
		}

		try
		{
			for (String line : Files.readAllLines(path))
			{
				String trimmed = line.trim();
				if (trimmed.isEmpty() || trimmed.startsWith("#"))
				{
					continue;
				}

				int equalsIndex = trimmed.indexOf('=');
				if (equalsIndex <= 0)
				{
					continue;
				}

				String key = trimmed.substring(0, equalsIndex).trim();
				String value = trimmed.substring(equalsIndex + 1).trim();
				if (key.isEmpty())
				{
					continue;
				}

				if ((value.startsWith("\"") && value.endsWith("\"")) || (value.startsWith("'") && value.endsWith("'")))
				{
					value = value.substring(1, value.length() - 1);
				}

				if (System.getenv(key) == null && System.getProperty(key) == null)
				{
					System.setProperty(key, value);
				}
			}
		}
		catch (IOException e)
		{
			throw new IllegalStateException("Failed to read .env file", e);
		}
	}
}
