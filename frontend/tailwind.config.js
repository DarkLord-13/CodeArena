import typography from '@tailwindcss/typography';

/** @type {import('tailwindcss').Config} */
export default {
  content: [
    "./index.html",
    "./src/**/*.{js,jsx,ts,tsx}",
  ],
  theme: {
    extend: {
      colors: {
        // Background layers
        'bg-primary': '#0a0a0a',
        'bg-secondary': '#111111',
        'bg-tertiary': '#1a1a1a',
        'bg-elevated': '#222222',

        // Text colors
        'text-primary': '#ffffff',
        'text-secondary': '#a0a0a0',
        'text-muted': '#666666',

        // Accent colors
        'accent-orange': '#f97316',
        'accent-green': '#22c55e',
        'accent-blue': '#3b82f6',
        'accent-red': '#ef4444',

        // Difficulty colors
        'difficulty-easy': '#22c55e',
        'difficulty-medium': '#f97316',
        'difficulty-hard': '#ef4444',
      },
      backgroundColor: {
        'primary': '#0a0a0a',
        'secondary': '#111111',
        'tertiary': '#1a1a1a',
        'elevated': '#222222',
      },
      textColor: {
        'primary': '#ffffff',
        'secondary': '#a0a0a0',
        'muted': '#666666',
      },
      borderColor: {
        'primary': '#333333',
        'secondary': '#444444',
      }
    },
  },
  plugins: [
    typography,
  ],
}

