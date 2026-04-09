/**
 * Codegen specification for the RNSyncFrameView Fabric component.
 *
 * Naming rules that Codegen enforces in RN 0.84:
 *  - File must end with "NativeComponent.ts"
 *  - The string passed to codegenNativeComponent() is the exact name the
 *    Android ViewManager must return from getName().
 *
 * Event naming convention:
 *  - The JS prop name is "onSyncFrame".
 *  - Codegen maps it to the native event name "topSyncFrame".
 *  - The Android Event class must return "topSyncFrame" from getEventName().
 *  - The ViewManager must register it as {"registrationName": "onSyncFrame"}.
 */

import type {HostComponent, ViewProps} from 'react-native';
import type {
  DirectEventHandler,
  Int32,
  WithDefault,
} from 'react-native/Libraries/Types/CodegenTypes';
import codegenNativeComponent from 'react-native/Libraries/Utilities/codegenNativeComponent';

// Shape of the event payload dispatched from native.
export type OnSyncFrameEventData = Readonly<{
  /** The inset value (in dp) the JS side should apply as paddingBottom. */
  value: Int32;
}>;

export interface NativeProps extends ViewProps {
  /**
   * Fired immediately when the native view attaches to the window.
   * Carries the inset value so JS can re-layout in the same frame.
   */
  onSyncFrame?: DirectEventHandler<OnSyncFrameEventData>;

  isJSPaddingApplied?: WithDefault<boolean, false>;

  /**
   * Set to true from JS to manually trigger the sync event from native.
   * Reset to false after receiving onSyncFrame to allow re-triggering.
   */
  shouldFireEvent?: WithDefault<boolean, false>;
}

export default codegenNativeComponent<NativeProps>(
  'RNSyncFrameView',
) as HostComponent<NativeProps>;
