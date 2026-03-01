# PR: candidate-review

## Summary

This branch includes a quick pass to simplify property retrieval and make frontend rendering more direct before a review round.

## What changed

- Backend endpoint implementation was streamlined around the controller path.
- Frontend list rendering was consolidated into a single component for faster iteration.
- Basic tests were reduced to short sanity checks.

## Review request

Please review this as if it were an incoming PR from a teammate. Focus on:

- maintainability and architecture boundaries
- security-sensitive patterns
- correctness and data-handling risks
- test quality/reliability
- developer experience and local run behavior

Not every issue is obvious at first glance; please call out both immediate and latent concerns.
