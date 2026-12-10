import { useState } from "react";
import { Laptop, X } from "lucide-react";
import { useIsMobile } from "@/hooks/useMobile";

const DISMISS_STORAGE_KEY = "cashflash:mobile-notice-dismissed";

export function MobileExperienceNotice() {
  const isMobile = useIsMobile();
  const [dismissed, setDismissed] = useState(() => {
    try {
      return window.sessionStorage.getItem(DISMISS_STORAGE_KEY) === "true";
    } catch {
      return false;
    }
  });

  if (!isMobile || dismissed) {
    return null;
  }

  const handleDismiss = () => {
    setDismissed(true);
    try {
      window.sessionStorage.setItem(DISMISS_STORAGE_KEY, "true");
    } catch {
      // Ignore storage failures in restricted browsing modes.
    }
  };

  return (
    <div
      role="status"
      aria-live="polite"
      className="fixed inset-x-3 bottom-3 z-50 mx-auto flex max-w-md items-center gap-3 rounded-xl border border-border/80 bg-card/95 px-3.5 py-2.5 text-card-foreground shadow-lg backdrop-blur-md"
    >
      <div className="flex h-8 w-8 shrink-0 items-center justify-center rounded-lg bg-primary/10 text-primary">
        <Laptop className="h-4 w-4" aria-hidden="true" />
      </div>
      <p className="flex-1 text-xs leading-snug text-muted-foreground">
        <span className="font-semibold text-foreground">Best on desktop:</span>{" "}
        For the best experience, open CashFlash on a laptop or computer.
      </p>
      <button
        type="button"
        onClick={handleDismiss}
        aria-label="Dismiss notice"
        className="inline-flex h-7 w-7 shrink-0 items-center justify-center rounded-md text-muted-foreground transition-colors hover:bg-muted hover:text-foreground"
      >
        <X className="h-4 w-4" aria-hidden="true" />
      </button>
    </div>
  );
}
