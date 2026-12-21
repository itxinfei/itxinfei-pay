import { defineConfig } from 'vite'
import vue from '@vitejs/plugin-vue'
import { resolve } from 'path'

export default defineConfig({
  plugins: [vue()],
  resolve: {
    alias: {
      '@': resolve(__dirname, 'src')
    }
  },
  css: {
    preprocessorOptions: {
      scss: {
        loadPaths: [resolve(__dirname, 'src/styles')],
        additionalData: (source: string, filename: string) => {
          const normalized = filename.replace(/\\/g, '/')
          if (normalized.includes('variables.scss') || normalized.includes('mixins.scss')) {
            return source
          }
          return `@use "variables.scss" as *;\n@use "mixins.scss" as *;\n` + source
        }
      }
    }
  },
  server: {
    host: '0.0.0.0',
    port: 8080,
    open: true,
    proxy: {
      '/merchant': {
        target: 'http://127.0.0.1:56010',
        changeOrigin: true,
        ws: true
      },
      '/uaa': {
        target: 'http://127.0.0.1:56010',
        changeOrigin: true,
        ws: true
      },
      '/user': {
        target: 'http://127.0.0.1:56010',
        changeOrigin: true,
        ws: true
      },
      '/operation': {
        target: 'http://127.0.0.1:56010',
        changeOrigin: true,
        ws: true
      },
      '/zuul': {
        target: 'http://127.0.0.1:56010',
        changeOrigin: true,
        ws: true
      }
    }
  },
  build: {
    outDir: 'dist',
    sourcemap: true
  }
})
