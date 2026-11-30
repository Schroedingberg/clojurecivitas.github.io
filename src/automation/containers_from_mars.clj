(ns automation.containers-from-mars)


;; I host a few services on a vps, i.e. mealie for coordinating weekly groceries shopping and paperless-ngx for document management.
;; I run them as docker containers, because that is what the official docs suggest.

;; In fact, they suggest to use docker compose.
;; I have used that in the past and it is a nice tool, especially if you need to get a job done.

;; But for my personal stack, I am not entirely happy with it.
;; That is, because for me the real value from self hosting comes from automations/integrations that I write
;; in order to make services work together, centralize information and integrate with my org-mode setup.
