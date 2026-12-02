# pixeldive

Async image-processing sessions over HTTP and gRPC.

## Package

| Item | Value |
|------|--------|
| GHCR | `ghcr.io/pirlruc/pixeldive` |
| Docker Hub | `pirlruc/pixeldive` (same digest) |
| Architectures | `linux/amd64` |
| User | non-root `65532:65532` |
| Ports | `8000` HTTP, `50051` gRPC |

Release `0.5.0` is the current image. Prefer a digest. Tags `0.1.0`, `0.2.0`, `0.3.0`, and `0.4.0` stay published.

| Tag | Digest |
|-----|--------|
| `0.5.0` / `latest` | `sha256:ad765faf339638c4939bd2b429170a14540ce0c9fc8da47934eacdec856f65e6` (tag index) |
| `0.5.0` `linux/amd64` | `sha256:2ca804caf3d3a55c1836cd5a8f41bffd1f2e1003417e1a0b3629bc245bdd5e9b` |

```bash
docker pull ghcr.io/pirlruc/pixeldive:0.5.0
docker pull ghcr.io/pirlruc/pixeldive@sha256:2ca804caf3d3a55c1836cd5a8f41bffd1f2e1003417e1a0b3629bc245bdd5e9b
```

`ci-run-*` tags are ephemeral CI handoff tags. They are not a release.

## What it does

FastAPI on port 8000 and grpc.aio on port 50051. PostgreSQL stores sessions. Image bytes default to `/data/images`. `/metrics` is unauthenticated Prometheus text on the HTTP port. Do not publish that port on a shared network.

The image sets no database password. Production requires `AUTH_REQUIRED=true`, TLS certificate and key files, and `HTTP_INSECURE=false` plus `GRPC_INSECURE=false`. `AUTO_CREATE_TABLES` defaults to false. Apply Alembic migrations first.

## Hardened run

```bash
docker run --rm \
  --read-only \
  --cap-drop ALL \
  --security-opt no-new-privileges \
  --user 65532:65532 \
  -p 127.0.0.1:8000:8000 \
  -p 127.0.0.1:50051:50051 \
  -e DATABASE_URL \
  -e AUTH_REQUIRED=true \
  -e API_KEYS \
  -v pixeldive-images:/data/images \
  ghcr.io/pirlruc/pixeldive:0.5.0
```

## License

MIT. Source: <https://github.com/pirlruc/pixeldive>
