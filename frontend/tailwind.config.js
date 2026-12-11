/** @type {import('tailwindcss').Config} */
export default {
  content: ['./index.html', './src/**/*.{ts,tsx}'],
  theme: {
    extend: {
      colors: {
        brand: {
          navy: '#1E3A5F',
          slate: '#334155',
          accent: '#2563EB',
        },
      },
    },
  },
  plugins: [],
};
