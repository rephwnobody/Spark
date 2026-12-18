# ColorOS 17 Lock for One UI 8.5 / 9.0 (LSPosed Module)

## Kalıcı İmza (Persistent Signing) Kurulumu
1. GitHub deposunu oluşturup tüm dosyaları yükleyin.
2. İlk **Actions** çalıştırmasında eğer `Secrets` tanımlı değilse workflow otomatik olarak `signing/release.jks` üretir ve `SAVE-TO-SECRETS-persistent-keystore` artifact'ı içinde sunar.
3. Artifact içindeki `KEYSTORE_SECRETS_INFO.txt` dosyasından Base64 metnini alıp şu **GitHub Repository Secrets** alanlarına kaydedin:
   - `KEYSTORE_BASE64`: `release.jks` dosyasının base64 çıktısı
   - `KEYSTORE_PASSWORD`: keystore şifresi (ilk üretimde `coloros17oneuilock`)
   - `KEY_ALIAS`: alias adı (ilk üretimde `coloros17lock`)
   - `KEY_PASSWORD`: key şifresi (ilk üretimde `coloros17oneuilock`)
4. Bundan sonraki tüm derlemelerde APK aynı kalıcı imza ile imzalanır ve eski sürümün üzerine veri kaybetmeden kurulur.
